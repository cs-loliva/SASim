package organisation;

import actors.CAAOStaff;
import application.*;
import patterns.AssignmentStrategy;
import scholarship.*;
import simulation.RandomSource;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Runs the program day to day: receives applications, screens them, interviews, refers and places scholars. */
public class CAAO {
    private final List<CAAOStaff> staff;
    private final ScholarshipProgram program;
    private final AssignmentStrategy assignmentStrategy;
    private final List<Application> received = new ArrayList<>();
    private int staffTurn = 0;
    private int mismatchCount = 0;

    public CAAO(List<CAAOStaff> staff, ScholarshipProgram program, AssignmentStrategy assignmentStrategy) {
        this.staff = staff;
        this.program = program;
        this.assignmentStrategy = assignmentStrategy;
    }

    public void openApplications() { received.clear(); }

    public void receive(Application a) { received.add(a); }

    private CAAOStaff nextStaff() {
        CAAOStaff s = staff.get(staffTurn % staff.size());
        staffTurn++;
        return s;
    }

    /**
     * At the deadline: paper screening -> authenticity check -> eligibility -> interview.
     * Each step moves the application through its legal statuses.
     */
    public void processAtDeadline(Application a, RandomSource random) {
        CAAOStaff officer = nextStaff();
        if (!officer.screen(a)) {
            a.transitionTo(ApplicationStatus.INCOMPLETE_REQUIREMENTS);
            return;
        }
        boolean authentic = true;
        for (DocumentRequirement d : a.getDocuments()) {
            if (!officer.verify(d)) authentic = false;
        }
        a.transitionTo(ApplicationStatus.UNDER_EVALUATION);
        if (!authentic) {                       // misrepresentation -> non-acceptance
            a.transitionTo(ApplicationStatus.NOT_ACCEPTED);
            return;
        }
        if (!a.isEligible()) {                  // polymorphism: each Application type has its own rule
            a.transitionTo(ApplicationStatus.NOT_QUALIFIED);
            return;
        }
        a.setInterview(interview(a, random));
        a.transitionTo(ApplicationStatus.FOR_INTERVIEW);
    }

    /** Interview ratings. CAAO gave no weights, so each criterion is just a Rating. */
    private InterviewEvaluation interview(Application a, RandomSource random) {
        double qpi = a.getApplicant().getRecord().getQpi();
        Rating readiness = qpi >= 3.2 ? Rating.HIGH : qpi >= 2.7 ? Rating.MODERATE : Rating.LOW;
        int need = a.getApplicant().getFinance().getNeedLevel();
        Rating financial = need >= 4 ? Rating.HIGH : need == 3 ? Rating.MODERATE : Rating.LOW;
        return new InterviewEvaluation(readiness, randomRating(random), randomRating(random),
                randomRating(random), financial, "Simulated interview");
    }

    private Rating randomRating(RandomSource random) {
        return Rating.values()[random.nextInt(Rating.values().length)];
    }

    public List<Application> applicationsWithStatus(ApplicationStatus s) {
        List<Application> out = new ArrayList<>();
        for (Application a : received) {
            if (a.getStatus() == s) out.add(a);
        }
        return out;
    }

    /** Issues the referral letter; the scholar moves NewlyApproved -> AwaitingAssignment. */
    public ReferralLetter issueReferral(StudentAssistant sa, LocalDate today) {
        ReferralLetter letter = nextStaff().issueReferral(sa, today);
        sa.getState().onReferral(sa);
        return letter;
    }

    /**
     * Tries offices chosen by the AssignmentStrategy. A failed schedule fit is a SCHEDULE_MISMATCH:
     * the scholar is re-referred, which costs retryDays each time. Returns false if no office fits.
     */
    public boolean placeScholar(StudentAssistant sa, ReferralLetter letter, List<Office> offices,
                                LocalDate semesterStart, int retryDays) {
        List<Office> candidates = new ArrayList<>(offices);
        int delay = 0;
        while (true) {
            Office office = assignmentStrategy.match(sa, candidates);
            if (office == null) return false;
            candidates.remove(office);
            DutySchedule proposed = office.getHead().requestSchedule();
            Assignment a = new Assignment(office, sa, semesterStart, letter, proposed);
            if (office.getHead().confirmFit(letter, proposed, sa.getStudent().availability())) {
                proposed.setApproved(true);
                a.setStatus(AssignmentStatus.CONFIRMED);
                office.takeSlot();
                sa.setAssignment(a);
                sa.setActiveFrom(semesterStart.plusDays(delay));
                sa.getState().onAssigned(sa);
                return true;
            }
            a.setStatus(AssignmentStatus.SCHEDULE_MISMATCH);
            sa.recordAttempt(a);
            mismatchCount++;
            delay += retryDays;
        }
    }

    /** Tries to move a scholar to a different office (after an evaluation recommends TRANSFER). */
    public boolean transferScholar(StudentAssistant sa, List<Office> offices, LocalDate today) {
        List<Office> candidates = new ArrayList<>(offices);
        candidates.remove(sa.getAssignment().getOffice());
        Office target = assignmentStrategy.match(sa, candidates);
        if (target == null) return false;
        DutySchedule proposed = target.getHead().requestSchedule();
        if (!target.getHead().confirmFit(sa.getAssignment().getReferral(), proposed, sa.getStudent().availability())) {
            return false;
        }
        sa.getAssignment().transfer(target, today);
        return true;
    }

    /** CAAO receives a submitted DTR. */
    public void receiveDtr(DailyTimeRecord d) { nextStaff().receiveDTR(d); }

    public List<Application> getReceived() { return Collections.unmodifiableList(received); }
    public List<CAAOStaff> getStaff() { return Collections.unmodifiableList(staff); }
    public ScholarshipProgram getProgram() { return program; }
    public int getMismatchCount() { return mismatchCount; }
}
