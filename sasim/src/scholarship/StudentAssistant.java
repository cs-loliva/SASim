package scholarship;

import actors.Student;
import application.AcademicTerm;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The scholar ROLE. A separate object linked to a Student, NOT a subclass:
 * a scholar can lose the scholarship and still be a student, and a Java object cannot change its class.
 */
public class StudentAssistant {
    private final String saId;
    private final Student student;
    private ScholarState state = new NewlyApproved();
    private final List<DailyTimeRecord> dtrs = new ArrayList<>();
    private final List<PerformanceEvaluation> evaluations = new ArrayList<>();
    private final List<Assignment> assignmentHistory = new ArrayList<>();
    private Assignment assignment;            // current placement (null until confirmed)
    private LocalDate activeFrom;
    private LocalDate firstDutyDate;
    private int reportedAbsences;

    public StudentAssistant(String saId, Student student) {
        this.saId = saId;
        this.student = student;
    }

    public void setState(ScholarState s) { this.state = s; }

    /** Total hours rendered. (The simulation covers one semester, so all DTRs belong to the term.) */
    public double hoursRendered(AcademicTerm t) {
        double sum = 0;
        for (DailyTimeRecord d : dtrs) sum += d.totalHours();
        return sum;
    }

    /** Scholar tells the office ahead of time that they cannot report. */
    public void reportUnableToDuty(LocalDate d) { reportedAbsences++; }

    public DailyTimeRecord findDtr(YearMonth m) {
        for (DailyTimeRecord d : dtrs) {
            if (d.getMonth().equals(m)) return d;
        }
        return null;
    }

    /** Next month's DTR only exists after the last one was submitted. The sim enforces that. */
    public DailyTimeRecord dtrFor(YearMonth m) {
        DailyTimeRecord existing = findDtr(m);
        if (existing != null) return existing;
        if (!dtrs.isEmpty() && dtrs.get(dtrs.size() - 1).getSubmittedOn() == null) {
            throw new IllegalStateException("previous DTR not yet submitted");
        }
        DailyTimeRecord created = new DailyTimeRecord(m);
        dtrs.add(created);
        return created;
    }

    public void recordEntry(AttendanceEntry e) {
        if (!state.acceptsDtrEntries()) {
            throw new IllegalStateException(saId + " is " + state.getName() + " and cannot log duty");
        }
        dtrFor(YearMonth.from(e.getDate())).add(e);
    }

    public void addEvaluation(PerformanceEvaluation e) { evaluations.add(e); }

    public void setAssignment(Assignment a) {
        this.assignment = a;
        assignmentHistory.add(a);
    }

    /** Remember a placement attempt that failed (e.g. schedule mismatch). */
    public void recordAttempt(Assignment a) { assignmentHistory.add(a); }

    public String getSaId() { return saId; }
    public Student getStudent() { return student; }
    public ScholarState getState() { return state; }
    public Assignment getAssignment() { return assignment; }
    public LocalDate getActiveFrom() { return activeFrom; }
    public void setActiveFrom(LocalDate d) { this.activeFrom = d; }
    public LocalDate getFirstDutyDate() { return firstDutyDate; }
    public void setFirstDutyDate(LocalDate d) { this.firstDutyDate = d; }
    public int getReportedAbsences() { return reportedAbsences; }
    public List<DailyTimeRecord> getDtrs() { return Collections.unmodifiableList(dtrs); }
    public List<PerformanceEvaluation> getEvaluations() { return Collections.unmodifiableList(evaluations); }
    public List<Assignment> getAssignmentHistory() { return Collections.unmodifiableList(assignmentHistory); }
}
