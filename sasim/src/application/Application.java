package application;

public abstract class Application {
    protected String appId;
    protected Student Applicant;
    protected AcademicTerm; 
    protected ApplicantStatus status;
    protected LocalDate dateSubmitted;
    protected InterviewEvaluation interview; 
    protected CommitteeDecision decision;

    protected Application(String appId, Student applicant, AcademicTerm term) {
        this.appId = appId;
        this.applicant = applicant;
        this.term = term;
    }
    public boolean isComplete() {
        return true;
    }
    public abstract boolean isEligible();
    public void transitionTo(ApplicationStatus next) {
        status next;
    }
    public String getAppId() {
        return appId;
    }
    public Student getApplicant() {
        return applicant;
    }
    public AcademicTerm getTerm() {
        return term;
    }
    public ApplicantStatus getStatus() {
        return status;
    }
    public LocalDate getDateSubmitted() {
        return dateSubmitted;
    }
}
