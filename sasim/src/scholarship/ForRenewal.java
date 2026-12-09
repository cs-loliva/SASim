package scholarship;

import application.ApplicationStatus;
import application.CommitteeDecision;

/** Grades and attendance are being checked. Active again if renewed, Terminated if the committee ends it. */
public class ForRenewal implements ScholarState {
    @Override
    public void onCommitteeDecision(StudentAssistant sa, CommitteeDecision d) {
        if (d.getOutcome() == ApplicationStatus.APPROVED) {
            sa.setState(new Active());
        } else {
            sa.setState(new Terminated());
        }
    }
    @Override public String getName() { return "ForRenewal"; }
}
