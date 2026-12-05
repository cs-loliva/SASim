package application;

public class RenewalApplication extends Application{
    private final StudentAssistant scholar;
    private boolean matriculationSubmitted;
    private boolean nextScheduleApproved;

    public RenewalApplication(String appId, Student applicant, AcademicTerm term, StudentAssistant scholar) {
        super(appId, applicant, term);
        this.scholar = scholar;  
    }

    @Override 
    public boolean isEligible() {
        return true;
    }

    public StudentAssistant getScholar() {
        return scholar;
    }

    public boolean isMatriculationSubmitted() {
        return matriculationSubmitted;
    }

    public void setMatriculationSubmitted(boolean matriculationSubmitted) {
        this.matriculationSubmitted = matriculationSubmitted;
    }

    public boolean isNextScheduleApproved() {
        return nextScheduleApproved;
    }

    public void setNextScheduleApproved(boolean nextScheduleApproved) {
        this.nextScheduleApproved = nextScheduleApproved;
    }
}
