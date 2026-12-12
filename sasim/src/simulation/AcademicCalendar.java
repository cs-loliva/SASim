package simulation;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

/** CAAO's dates. All configurable because they change yearly. Events are scheduled off these. */
public class AcademicCalendar {
    private final LocalDate applicationsOpen;
    private final LocalDate deadline;
    private final LocalDate resultsRelease;
    private final LocalDate semesterStart;
    private final LocalDate semesterEnd;
    private final Set<LocalDate> holidays;

    public AcademicCalendar(LocalDate applicationsOpen, LocalDate deadline, LocalDate resultsRelease,
                            LocalDate semesterStart, LocalDate semesterEnd, Set<LocalDate> holidays) {
        this.applicationsOpen = applicationsOpen;
        this.deadline = deadline;
        this.resultsRelease = resultsRelease;
        this.semesterStart = semesterStart;
        this.semesterEnd = semesterEnd;
        this.holidays = holidays;
    }

    /**
     * Apps open early November, deadline 2nd week of March, results ~2.5 weeks before classes.
     * Semester = 21 weeks, because 5 days x 3 hrs x 21 weeks = 315 hours.
     * Holidays are a small simplification (a few national holidays only).
     */
    public static AcademicCalendar defaultCalendar() {
        return new AcademicCalendar(
                LocalDate.of(2026, 11, 2), LocalDate.of(2027, 3, 12), LocalDate.of(2027, 7, 16),
                LocalDate.of(2027, 8, 2), LocalDate.of(2027, 12, 24),
                Set.of(LocalDate.of(2027, 8, 30), LocalDate.of(2027, 11, 1),
                       LocalDate.of(2027, 11, 30), LocalDate.of(2027, 12, 8)));
    }

    /** Skips weekends and holidays. */
    public boolean isDutyDay(LocalDate d) {
        DayOfWeek w = d.getDayOfWeek();
        return w != DayOfWeek.SATURDAY && w != DayOfWeek.SUNDAY && !holidays.contains(d);
    }

    public LocalDate getApplicationsOpen() { return applicationsOpen; }
    public LocalDate getDeadline() { return deadline; }
    public LocalDate getResultsRelease() { return resultsRelease; }
    public LocalDate getSemesterStart() { return semesterStart; }
    public LocalDate getSemesterEnd() { return semesterEnd; }
}
