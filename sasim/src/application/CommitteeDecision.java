package application;

public class CommitteeDecision {
    private final LocalDate date;
    private final ApplicationStatus outcome;
    private final String remarks;

    public CommitteeDecision(LocalDate date, ApplicationStatus outcome, String remarks) {
        this.date = date;
        this.outcome = outcome;
        this.remarks = remarks;
    }

    public LocalDate getDate() {
        return date;
    }
    public ApplicationStatus getOutcome() {
        return outcome;
    }
    public String getRemarks() {
        return remarks;
    }
}
