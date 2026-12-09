package scholarship;

import java.time.LocalDate;
import java.time.YearMonth;

/** On duty. The ONLY state that takes DTR entries. Goes to ForRenewal at semester end. */
public class Active implements ScholarState {
    @Override public boolean acceptsDtrEntries() { return true; }

    /** Office head attests the month's DTR, then the scholar submits it. */
    @Override
    public void onMonthEnd(StudentAssistant sa, LocalDate date) {
        DailyTimeRecord dtr = sa.findDtr(YearMonth.from(date));
        if (dtr != null && dtr.getSubmittedOn() == null) {
            sa.getAssignment().getOffice().getHead().attest(dtr);
            dtr.setSubmittedOn(date);
        }
    }

    @Override public void onSemesterEnd(StudentAssistant sa) { sa.setState(new ForRenewal()); }
    @Override public String getName() { return "Active"; }
}
