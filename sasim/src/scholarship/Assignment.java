package scholarship;

import organisation.Office;

import java.time.LocalDate;

/**
 * ASSOCIATION CLASS: the scholar-office link has its own data (referral date, status, letter, schedule).
 * A transfer ends this assignment and starts a new one, so work history is kept.
 */
public class Assignment {
    private final Office office;
    private final StudentAssistant scholar;
    private final LocalDate referralDate;
    private AssignmentStatus status;
    private final ReferralLetter referral;
    private final DutySchedule schedule;

    public Assignment(Office office, StudentAssistant scholar, LocalDate referralDate,
                      ReferralLetter referral, DutySchedule schedule) {
        this.office = office;
        this.scholar = scholar;
        this.referralDate = referralDate;
        this.referral = referral;
        this.schedule = schedule;
        this.status = AssignmentStatus.REFERRED;
    }

    /** Ends this assignment and starts a new CONFIRMED one at another office. */
    public Assignment transfer(Office to, LocalDate today) {
        this.status = AssignmentStatus.TRANSFERRED;
        office.releaseSlot();
        DutySchedule newSchedule = to.getHead().requestSchedule();
        newSchedule.setApproved(true);
        Assignment next = new Assignment(to, scholar, today, referral, newSchedule);
        next.status = AssignmentStatus.CONFIRMED;
        to.takeSlot();
        scholar.setAssignment(next);
        return next;
    }

    public Office getOffice() { return office; }
    public StudentAssistant getScholar() { return scholar; }
    public LocalDate getReferralDate() { return referralDate; }
    public AssignmentStatus getStatus() { return status; }
    public void setStatus(AssignmentStatus status) { this.status = status; }
    public ReferralLetter getReferral() { return referral; }
    public DutySchedule getSchedule() { return schedule; }
}
