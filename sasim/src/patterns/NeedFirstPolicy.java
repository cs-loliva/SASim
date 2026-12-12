package patterns;

import application.Application;
import application.ApplicationStatus;
import application.Rating;
import organisation.ScholarshipProgram;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Default policy: approves the highest financial need first until slots run out, then waitlists the rest.
 * Matches CAAO prioritising financially challenged applicants.
 */
public class NeedFirstPolicy implements DecisionPolicy {

    @Override
    public List<Application> prioritise(List<Application> applications) {
        List<Application> sorted = new ArrayList<>(applications);
        sorted.sort(Comparator.comparingInt((Application a) -> a.getApplicant().getFinance().getNeedLevel()).reversed());
        return sorted;
    }

    @Override
    public ApplicationStatus decide(Application a, ScholarshipProgram p) {
        if (p.hasSlot()) return ApplicationStatus.APPROVED;
        // No slot: waitlist if the interview showed commitment, otherwise "not a priority at this time".
        boolean committed = a.getInterview() != null && a.getInterview().getCommitment() != Rating.LOW;
        return committed ? ApplicationStatus.WAITLISTED : ApplicationStatus.NOT_A_PRIORITY_AT_THIS_TIME;
    }
}
