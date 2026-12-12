package patterns;

import application.Application;
import application.ApplicationStatus;
import organisation.ScholarshipProgram;

import java.util.List;

/**
 * STRATEGY pattern: stands in for the committee's CONFIDENTIAL judgment.
 * Returns APPROVED, NOT_A_PRIORITY_AT_THIS_TIME or WAITLISTED.
 */
public interface DecisionPolicy {
    ApplicationStatus decide(Application a, ScholarshipProgram p);

    /** The order the committee reviews applicants in (default: as received). */
    default List<Application> prioritise(List<Application> applications) { return applications; }
}
