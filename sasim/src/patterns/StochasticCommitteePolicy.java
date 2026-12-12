package patterns;

import application.Application;
import application.ApplicationStatus;
import organisation.ScholarshipProgram;
import simulation.RandomSource;

/**
 * Stands in for judgment we cannot see: approves eligible applicants at a set probability while slots last.
 * Compare it with NeedFirst to see how much the unknown criteria could change the results.
 */
public class StochasticCommitteePolicy implements DecisionPolicy {
    private final double pApprove;       // assumption
    private final RandomSource random;

    public StochasticCommitteePolicy(double pApprove, RandomSource random) {
        this.pApprove = pApprove;
        this.random = random;
    }

    @Override
    public ApplicationStatus decide(Application a, ScholarshipProgram p) {
        if (p.hasSlot() && random.bernoulli(pApprove)) return ApplicationStatus.APPROVED;
        return random.bernoulli(0.5) ? ApplicationStatus.WAITLISTED : ApplicationStatus.NOT_A_PRIORITY_AT_THIS_TIME;
    }
}
