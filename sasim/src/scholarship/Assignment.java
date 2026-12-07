package scholarship;

import java.time.LocalDate;
import organisation.Office;

public class Assignment {
    private final Office Office;
    private final StudentAssistant scholar;
    private final LocalDate referralDate;
    private AssignmentStatus status = AssignmentStatus.REFERRED;
    private final ReferralLetter referral; 
    private final DutySchedule schedule;

    public Assignment(Office Office, StudentAssistant scholar, LocalDate referralDate, ReferralLetter referral, DutySchedule schedule) {
        this.office = office;
        this.scholar = scholar;
        this.referral = referral;
        this.schedule = schedule;
    }

    public Assignment transfer(Office to) {
        status = AssignmentStatus.TRANSFERED;
        office.releaseSlot();
        to.takeSlot();
        Assignment next = new Assignment(to, scholar, referralDate, referral, schedule);

        next.setStatus(AssignmentStatus.CONFIRMED);

        scholar.setAssignment(next);
        return next;
    }

    public office getOffice() {
        return office;
    }
    public StudentAssistant getScholar() {
        return scholar;
    }
    public LocalDate getReferralDate() {
        return referralDate;
    }
    public AssignmentStatus getStatus() {
        return status;
    }
    public void setStatus (AssignmentStatus statu) {
        this.status = status;
    }
    public ReferralLetter getReferral() {
        return referral;
    }
    public DutySchedule getSchedule() {
        return schedule;
    }
}