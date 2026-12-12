package patterns;

import scholarship.AttendanceEntry;
import scholarship.DutySlot;
import scholarship.StudentAssistant;
import simulation.RandomSource;

import java.time.LocalDate;

/** Rolls absent, late or on time for each duty slot. CAAO gave no rates, so both probabilities are assumptions. */
public class StochasticAttendanceModel implements AttendanceModel {
    private final double pAbsent;
    private final double pLate;
    private final RandomSource random;

    public StochasticAttendanceModel(double pAbsent, double pLate, RandomSource random) {
        this.pAbsent = pAbsent;
        this.pLate = pLate;
        this.random = random;
    }

    @Override
    public AttendanceEntry simulate(StudentAssistant sa, DutySlot slot, LocalDate date) {
        if (random.bernoulli(pAbsent)) {
            boolean told = random.bernoulli(0.7);          // most absences are reported ahead of time
            if (told) sa.reportUnableToDuty(date);
            return new AttendanceEntry(date, null, null, told);
        }
        if (random.bernoulli(pLate)) {
            return new AttendanceEntry(date, slot.getStart().plusMinutes(30), slot.getEnd(), false);
        }
        return new AttendanceEntry(date, slot.getStart(), slot.getEnd(), false);
    }
}
