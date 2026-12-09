package scholarship;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

/** One DTR line: date, time in/out, and whether the scholar told the office about an absence ahead of time. */
public class AttendanceEntry {
    private final LocalDate date;
    private final LocalTime timeIn;      // null = absent
    private final LocalTime timeOut;     // null = absent
    private final boolean absenceReported;

    public AttendanceEntry(LocalDate date, LocalTime timeIn, LocalTime timeOut, boolean absenceReported) {
        this.date = date;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.absenceReported = absenceReported;
    }

    public double hours() {
        if (timeIn == null || timeOut == null) return 0;
        return Duration.between(timeIn, timeOut).toMinutes() / 60.0;
    }

    public boolean isAbsent() { return timeIn == null; }
    public LocalDate getDate() { return date; }
    public LocalTime getTimeIn() { return timeIn; }
    public LocalTime getTimeOut() { return timeOut; }
    public boolean isAbsenceReported() { return absenceReported; }
}
