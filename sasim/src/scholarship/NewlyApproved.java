package scholarship;

/** Approved, no referral yet. Next: AwaitingAssignment when CAAO issues the referral letter. */
public class NewlyApproved implements ScholarState {
    @Override public void onReferral(StudentAssistant sa) { sa.setState(new AwaitingAssignment()); }
    @Override public String getName() { return "NewlyApproved"; }
}
