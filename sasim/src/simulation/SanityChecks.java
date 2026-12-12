package simulation;

import actors.*;
import application.*;
import organisation.Department;
import organisation.Office;
import scholarship.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

/** Quick self-checks of the key rules. Run: java -cp out simulation.SanityChecks */
public class SanityChecks {
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) failed++;
    }

    private static Student student(double qpi) {
        return new Student("S1", "Test", "2026-S1", "BS CS", 2, new AcademicRecord(qpi, false, false, false),
                new FinancialProfile(true, 3), new ClassSchedule());
    }

    private static Office office(String name, int slots, int hour) {
        return new Department(name, slots, Set.of(), new OfficeHead("H", "Head", "Head"), LocalTime.of(hour, 0));
    }

    private static AttendanceEntry entry(LocalDate d) {
        return new AttendanceEntry(d, LocalTime.of(8, 0), LocalTime.of(11, 0), false);
    }

    public static void main(String[] args) {
        // 1. Academic standing rule (QPI 2.5, no failing / AF / INC)
        check("QPI 2.5 passes", new AcademicRecord(2.5, false, false, false).meetsStanding());
        check("QPI 2.49 fails", !new AcademicRecord(2.49, false, false, false).meetsStanding());
        check("failing grade fails", !new AcademicRecord(3.5, true, false, false).meetsStanding());

        // 2. Application status guard
        Application a = new ContinuingApplication("A1", student(3.0), new AcademicTerm("2027-2028", 1));
        a.submit(LocalDate.of(2027, 1, 1));
        boolean blocked = false;
        try { a.transitionTo(ApplicationStatus.APPROVED); } catch (IllegalStateException e) { blocked = true; }
        check("SUBMITTED -> APPROVED is blocked", blocked);

        // 3. Time blocks: back-to-back is NOT an overlap
        TimeBlock t1 = new TimeBlock(DayOfWeek.MONDAY, LocalTime.of(8, 0), LocalTime.of(11, 0));
        TimeBlock t2 = new TimeBlock(DayOfWeek.MONDAY, LocalTime.of(11, 0), LocalTime.of(14, 0));
        TimeBlock t3 = new TimeBlock(DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(12, 0));
        check("8-11 and 11-14 do not overlap", !t1.overlaps(t2));
        check("8-11 and 10-12 overlap", t1.overlaps(t3));

        // 4. State pattern: Terminated ignores everything and cannot log duty
        StudentAssistant sa = new StudentAssistant("SA-1", student(3.0));
        sa.setState(new Terminated());
        boolean refused = false;
        try { sa.recordEntry(entry(LocalDate.of(2027, 8, 2))); } catch (IllegalStateException e) { refused = true; }
        check("Terminated scholar cannot log duty", refused);

        // 5. Next month's DTR only after the last one is submitted
        sa.setState(new Active());
        sa.recordEntry(entry(LocalDate.of(2027, 8, 2)));
        boolean gated = false;
        try { sa.recordEntry(entry(LocalDate.of(2027, 9, 1))); } catch (IllegalStateException e) { gated = true; }
        check("September DTR blocked until August is submitted", gated);
        sa.findDtr(java.time.YearMonth.of(2027, 8)).setSubmittedOn(LocalDate.of(2027, 8, 31));
        sa.recordEntry(entry(LocalDate.of(2027, 9, 1)));
        check("September DTR allowed after August submitted", sa.findDtr(java.time.YearMonth.of(2027, 9)) != null);

        // 6. Transfer: old slot released, new slot taken, history kept
        Office from = office("From", 2, 8), to = office("To", 2, 13);
        StudentAssistant mover = new StudentAssistant("SA-2", student(3.0));
        from.takeSlot();
        DutySchedule sched = from.getHead().requestSchedule();
        Assignment first = new Assignment(from, mover, LocalDate.of(2027, 7, 16),
                new ReferralLetter(LocalDate.of(2027, 7, 16), null), sched);
        first.setStatus(AssignmentStatus.CONFIRMED);
        mover.setAssignment(first);
        Assignment second = first.transfer(to, LocalDate.of(2027, 12, 24));
        check("transfer frees the old slot", from.getAvailableSlots() == 2);
        check("transfer takes a new slot", to.getAvailableSlots() == 1);
        check("old assignment marked TRANSFERRED", first.getStatus() == AssignmentStatus.TRANSFERRED);
        check("new assignment is current and CONFIRMED",
                mover.getAssignment() == second && second.getStatus() == AssignmentStatus.CONFIRMED);
        check("assignment history is kept", mover.getAssignmentHistory().size() == 2);

        // 7. Duty schedule is 15 hours a week (5 days x 3 h) -> 21 weeks = 315 hours
        check("weekly duty hours = 15", from.getHead().requestSchedule().weeklyHours() == 15.0);

        System.out.println(failed == 0 ? "\nAll checks passed." : "\n" + failed + " check(s) FAILED.");
    }
}
