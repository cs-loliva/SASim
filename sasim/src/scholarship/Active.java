package scholarship;

public class Active implements ScholarState {
    @Override 
    public boolean acceptsDtrEntries() {
        return true;
    }

    @Override 
    public void onSemesterEnd(StudentAssistant sa) {
        sa.setState(new forRenewal());
    }
}