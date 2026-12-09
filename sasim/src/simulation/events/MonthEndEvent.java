package simulation.events;

import organisation.CAAO;
import scholarship.DailyTimeRecord;
import scholarship.StudentAssistant;
import simulation.SimEvent;
import simulation.SimulationEngine;

import java.time.LocalDate;
import java.time.YearMonth;

/** DTRs are attested by the office head and submitted to CAAO. The next DTR can then be issued. */
public class MonthEndEvent extends SimEvent {
    public MonthEndEvent(LocalDate date) { super(date); }

    @Override public int priority() { return 10; }      // after that day's duty entries

    @Override
    public void execute(SimulationEngine eng) {
        CAAO caao = eng.getUniversity().getCaao();
        YearMonth month = YearMonth.from(date);
        for (StudentAssistant sa : caao.getProgram().getScholars()) {
            DailyTimeRecord dtr = sa.findDtr(month);
            boolean open = dtr != null && dtr.getSubmittedOn() == null;
            sa.getState().onMonthEnd(sa, date);
            if (open && dtr.getSubmittedOn() != null) caao.receiveDtr(dtr);
        }
    }
}
