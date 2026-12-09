package scholarship;

import actors.CAAOStaff;

import java.time.LocalDate;

/** CAAO gives one to each approved student to bring to the office head. */
public class ReferralLetter {
    private final LocalDate issuedOn;
    private final CAAOStaff issuedBy;

    public ReferralLetter(LocalDate issuedOn, CAAOStaff issuedBy) {
        this.issuedOn = issuedOn;
        this.issuedBy = issuedBy;
    }

    public LocalDate getIssuedOn() { return issuedOn; }
    public CAAOStaff getIssuedBy() { return issuedBy; }
}
