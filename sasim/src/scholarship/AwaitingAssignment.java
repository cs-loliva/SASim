package scholarship;

/** Has a referral, waiting for an office that fits. Next: Assigned. */
public class AwaitingAssignment implements ScholarState {
    @Override public void onAssigned(StudentAssistant sa) { sa.setState(new Assigned()); }
    @Override public String getName() { return "AwaitingAssignment"; }
}
