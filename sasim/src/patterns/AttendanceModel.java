package patterns;

import scholarship.AttendanceEntry;
import scholarship.DutySlot;
import scholarship.StudentAssistant;

import java.time.LocalDate;

/** STRATEGY: makes one day's attendance for a scholar. Interface so a better model can replace it. */
public interface AttendanceModel {
    AttendanceEntry simulate(StudentAssistant sa, DutySlot slot, LocalDate date);
}
