package application;

public class IncomingApplication extends Application {
    private final ExamResult examResult;

    public IncomingApplication(String appId, Student applicant, AcademicTerm term, ExamResult examResult) {
        super(appId, applicant, term);
        this.examResult = examResult;
    }

    @Override 
    public boolean isEligible() {
        return examResult.isQualified();
    }

    public ExamResult getExamResult() {
        return examResult;
    }
}
