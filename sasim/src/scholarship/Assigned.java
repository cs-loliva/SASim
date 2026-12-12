package scholarship;

import java.time.LocalDate;

/** Office head confirmed the fit. Becomes Active on the first duty day on or after the start date. */
public class Assigned implements ScholarState {
    @Override
    public void onDutyDay(StudentAssistant sa, LocalDate date) {
        if (!date.isBefore(sa.getActiveFrom())) {
            sa.setFirstDutyDate(date);
            sa.setState(new Active());
        }
    }
    @Override public String getName() { return "Assigned"; }
}
