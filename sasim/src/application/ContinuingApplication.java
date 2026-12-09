package application;

import actors.Student;

/** An enrolled student applying for the first time. Eligibility = their AcademicRecord's standing. */
public class ContinuingApplication extends Application {

    public ContinuingApplication(String appId, Student applicant, AcademicTerm term) {
        super(appId, applicant, term);
    }

    @Override
    public boolean isEligible() {
        return applicant.getRecord().meetsStanding();
    }
}
