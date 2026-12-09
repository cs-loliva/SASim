package simulation;

import java.time.LocalDate;

/** Holds the simulation date. Time only moves forward. */
public class SimulationClock {
    private LocalDate today;
    private final AcademicCalendar calendar;

    public SimulationClock(AcademicCalendar calendar) {
        this.calendar = calendar;
        this.today = calendar.getApplicationsOpen();
    }

    /** Jump to the date of the next event. */
    public void advanceTo(LocalDate date) {
        if (date.isBefore(today)) throw new IllegalStateException("clock cannot go backwards");
        today = date;
    }

    public LocalDate getToday() { return today; }
    public AcademicCalendar getCalendar() { return calendar; }
}
