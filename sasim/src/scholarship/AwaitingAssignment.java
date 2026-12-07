package scholarship;

public class AwaitingAssignment implements ScholarState {
    @Override 
    public void onAssigned(StudentAssistant sa) {
        sa.setState(new Assigned());
    }
}