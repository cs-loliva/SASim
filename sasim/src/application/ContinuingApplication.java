package application;

public class ContinuingApplication extends Application {
    public ContinuingApplication(String appId, Student applicant, AcademicTerm term) {
        super(appId, applicant, term);
    }

    @Override
    public boolean isEligible() {
        return true; // Placeholder
    }
}

