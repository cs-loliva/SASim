package organisation;

import application.*;
import patterns.DecisionPolicy;
import scholarship.StudentAssistant;

import java.time.LocalDate;
import java.util.List;

/**
 * The committee decides awards (staff do not). Its criteria are CONFIDENTIAL, so it uses a swappable
 * DecisionPolicy and the simulation never fakes real criteria. Also decides termination reviews.
 */
public class ScholarshipCommittee {
    private final DecisionPolicy policy;

    public ScholarshipCommittee(DecisionPolicy policy) { this.policy = policy; }

    /** The order the committee goes through applicants (set by the policy). */
    public List<Application> order(List<Application> applications) {
        return policy.prioritise(applications);
    }

    public CommitteeDecision decide(Application a, ScholarshipProgram program, LocalDate today) {
        ApplicationStatus outcome = policy.decide(a, program);
        if (outcome == ApplicationStatus.APPROVED) {
            program.reserve();
        } else if (outcome == ApplicationStatus.WAITLISTED) {
            program.getWaitlist().enqueue(a);
        }
        a.transitionTo(outcome);
        CommitteeDecision d = new CommitteeDecision(today, outcome, "Decided by " + policy.getClass().getSimpleName());
        a.setDecision(d);
        return d;
    }

    /**
     * Renewal decision. Status path for renewals: SUBMITTED -> UNDER_EVALUATION -> FOR_INTERVIEW (committee review)
     * -> APPROVED, or UNDER_EVALUATION -> NOT_QUALIFIED. 'referred' = office head referred the scholar to the committee.
     */
    public CommitteeDecision decideRenewal(RenewalApplication r, boolean referred, LocalDate today) {
        r.transitionTo(ApplicationStatus.UNDER_EVALUATION);
        CommitteeDecision d;
        if (r.isEligible() && !referred) {
            r.transitionTo(ApplicationStatus.FOR_INTERVIEW);
            r.transitionTo(ApplicationStatus.APPROVED);
            d = new CommitteeDecision(today, ApplicationStatus.APPROVED, "Renewed");
        } else {
            r.transitionTo(ApplicationStatus.NOT_QUALIFIED);
            d = reviewTermination(r.getScholar(), today);
        }
        r.setDecision(d);
        return d;
    }

    /** Called when a scholar fails renewal or is referred. (Appeals are outside the model.) */
    public CommitteeDecision reviewTermination(StudentAssistant sa, LocalDate today) {
        return new CommitteeDecision(today, ApplicationStatus.NOT_QUALIFIED, "Scholarship ended after review");
    }
}
