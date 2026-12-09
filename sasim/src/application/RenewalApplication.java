package application;

import actors.Student;
import scholarship.StudentAssistant;

/**
 * A scholar continuing next semester. Needs grades, attendance, the matriculation form and
 * next semester's approved schedule. Without it the simulation would end after one semester.
 */
public class RenewalApplication extends Application {
    private final StudentAssistant scholar;
    private final double requiredHours;           // hours needed to renew (assumption-based)
    private boolean matriculationSubmitted;
    private boolean nextScheduleApproved;

    public RenewalApplication(String appId, Student applicant, AcademicTerm term,
                              StudentAssistant scholar, double requiredHours) {
        super(appId, applicant, term);
        this.scholar = scholar;
        this.requiredHours = requiredHours;
    }

    @Override
    public boolean isEligible() {
        return applicant.getRecord().meetsStanding()
                && scholar.hoursRendered(term) >= requiredHours
                && matriculationSubmitted
                && nextScheduleApproved;
    }

    public StudentAssistant getScholar() { return scholar; }
    public boolean isMatriculationSubmitted() { return matriculationSubmitted; }
    public void setMatriculationSubmitted(boolean v) { this.matriculationSubmitted = v; }
    public boolean isNextScheduleApproved() { return nextScheduleApproved; }
    public void setNextScheduleApproved(boolean v) { this.nextScheduleApproved = v; }
}
