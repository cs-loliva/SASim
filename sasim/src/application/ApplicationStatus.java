package application;

/**
 * The stages an application goes through.
 * Labels from CAAO: INCOMPLETE_REQUIREMENTS, UNDER_EVALUATION, FOR_INTERVIEW, APPROVED,
 * NOT_A_PRIORITY_AT_THIS_TIME, WAITLISTED.
 * Our own labels (the sim needs a name): SUBMITTED, NOT_QUALIFIED, NOT_ACCEPTED.
 * Note: there is no REJECTED. CAAO avoids that word for applicants cut for lack of slots.
 */
public enum ApplicationStatus {
    SUBMITTED,
    INCOMPLETE_REQUIREMENTS,
    UNDER_EVALUATION,
    FOR_INTERVIEW,
    APPROVED,
    NOT_A_PRIORITY_AT_THIS_TIME,
    WAITLISTED,
    NOT_QUALIFIED,
    NOT_ACCEPTED;

    /** Is moving from this status to 'next' a legal step in the CAAO process? */
    public boolean canMoveTo(ApplicationStatus next) {
        return switch (this) {
            case SUBMITTED -> next == INCOMPLETE_REQUIREMENTS || next == UNDER_EVALUATION
                    || next == NOT_QUALIFIED;
            case INCOMPLETE_REQUIREMENTS -> next == UNDER_EVALUATION || next == NOT_ACCEPTED;
            case UNDER_EVALUATION -> next == FOR_INTERVIEW || next == NOT_QUALIFIED
                    || next == NOT_ACCEPTED;
            case FOR_INTERVIEW -> next == APPROVED || next == NOT_A_PRIORITY_AT_THIS_TIME
                    || next == WAITLISTED || next == NOT_ACCEPTED;
            case WAITLISTED -> next == APPROVED || next == NOT_A_PRIORITY_AT_THIS_TIME;
            // Final outcomes: nothing can follow them.
            case APPROVED, NOT_A_PRIORITY_AT_THIS_TIME, NOT_QUALIFIED, NOT_ACCEPTED -> false;
        };
    }
}
