package scholarship;

import java.util.LocalDate;
import java.util.LocalTime;

public class AttendanceEntry {
    private final LocalDate date;
    private final LocalTime timeIn;
    private final LocalTime timeOut;
    private final boolean absenceReported;

    public AttendanceEntry(LocalDate date, LocalTime timeIn, LocalTime timeOut, boolean absenceReported){
        this.date = date;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.absenceReported = absenceReported;
    }

    public double hours() {
        // simconfig.dailydutyhours placeholder 
    }
    public LocalDate getDate() {
        return date;
    }
    public LocalTime getTimeIn() {
        return timeIn;
    }
    public LocalTime getTimeOut() {
        return timeOut;
    }
    public boolean isAbsenceReported() {
        return absenceReported;
    }
}