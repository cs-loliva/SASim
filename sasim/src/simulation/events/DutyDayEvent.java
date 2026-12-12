package simulation.events;

import scholarship.AttendanceEntry;
import scholarship.DutySlot;
import scholarship.StudentAssistant;
import simulation.SimEvent;
import simulation.SimulationEngine;

import java.time.LocalDate;

/** The attendance model makes an entry for each Active scholar. Only Active scholars take entries. */
public class DutyDayEvent extends SimEvent {
    public DutyDayEvent(LocalDate date) { super(date); }

    @Override
    public void execute(SimulationEngine eng) {
        for (StudentAssistant sa : eng.getUniversity().getCaao().getProgram().getScholars()) {
            sa.getState().onDutyDay(sa, date);          // Assigned -> Active on the first duty day
            if (!sa.getState().acceptsDtrEntries()) continue;
            DutySlot slot = sa.getAssignment().getSchedule().slotOn(date.getDayOfWeek());
            if (slot == null) continue;
            AttendanceEntry entry = eng.getAttendanceModel().simulate(sa, slot, date);
            sa.recordEntry(entry);
        }
    }
}
