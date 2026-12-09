package actors;

import application.Application;
import application.DocumentRequirement;
import scholarship.DailyTimeRecord;
import scholarship.ReferralLetter;
import scholarship.StudentAssistant;

import java.time.LocalDate;

/** CAAO staff: checks applications and documents, issues referrals, receives DTRs. (The COMMITTEE awards, not staff.) */
public class CAAOStaff extends Personnel {
    private int dtrsReceived;

    public CAAOStaff(String id, String name, String position) {
        super(id, name, position);
    }

    /** Paper screening: is the application complete? */
    public boolean screen(Application a) { return a.isComplete(); }

    /** Checks one document: submitted AND authentic. Records the result on the document. */
    public boolean verify(DocumentRequirement d) {
        boolean ok = d.isSubmitted() && d.isAuthentic();
        d.setVerified(ok);
        return ok;
    }

    public ReferralLetter issueReferral(StudentAssistant sa, LocalDate today) {
        return new ReferralLetter(today, this);
    }

    /** Only an attested DTR is accepted. */
    public void receiveDTR(DailyTimeRecord d) {
        if (!d.isAttested()) throw new IllegalStateException("DTR must be attested by the office head first");
        dtrsReceived++;
    }

    public int getDtrsReceived() { return dtrsReceived; }
}
