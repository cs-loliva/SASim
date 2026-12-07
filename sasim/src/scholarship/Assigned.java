package scholarship;

public class Assigned implements ScholarState {
    @Override 
    public void onDutyDay(StudentAssistant sa) {
        sa.setState(new Active());
    }
}