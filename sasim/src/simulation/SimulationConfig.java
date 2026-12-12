package simulation;

/**
 * Every number that controls a run, in ONE place.
 *  - CONFIRMED by CAAO in the interview -> static final constants.
 *  - ASSUMPTIONS (CAAO never said) -> normal fields: change them between runs
 *    to see how sensitive the results are.
 */
public class SimulationConfig {

    // ---- Confirmed by CAAO (read-only) ----
    public static final int TUITION_UNITS = 21;
    public static final int REQUIRED_HOURS = 315;
    public static final int DAILY_DUTY_HOURS = 3;
    public static final double MIN_QPI = 2.5;

    // ---- Assumptions (configurable) ----
    private int scholarSlots = 199;          // "around 199" historically; funding is changing
    private double pExamPass = 0.60;         // ITO gave no cutoff
    private int incomingApplicants = 300;
    private int continuingApplicants = 400;
    private double pDocumentSubmitted = 0.97;// chance each required document is submitted
    private double pDocumentAuthentic = 0.98;// chance a submitted document passes authenticity check
    private double pApprove = 0.60;          // StochasticCommitteePolicy: approval chance while slots last
    private double pAbsent = 0.05;           // chance a scholar misses a duty day
    private double pLate = 0.10;             // chance a present scholar arrives 30 min late
    private double pFailingGrade = 0.04;     // chance of a failing grade for next-term record
    private double pRenewalDocs = 0.98;      // chance matriculation form / approved schedule are on time
    private double minHoursFraction = 0.85;  // share of 315 hrs needed to renew (absence/make-up rules unknown)
    private int mismatchRetryDays = 7;       // delay each time a referral fails on schedule fit
    private long seed = 42L;                 // same seed = same run

    public int getScholarSlots() { return scholarSlots; }
    public void setScholarSlots(int v) { scholarSlots = v; }
    public double getPExamPass() { return pExamPass; }
    public void setPExamPass(double v) { pExamPass = v; }
    public int getIncomingApplicants() { return incomingApplicants; }
    public void setIncomingApplicants(int v) { incomingApplicants = v; }
    public int getContinuingApplicants() { return continuingApplicants; }
    public void setContinuingApplicants(int v) { continuingApplicants = v; }
    public double getPDocumentSubmitted() { return pDocumentSubmitted; }
    public void setPDocumentSubmitted(double v) { pDocumentSubmitted = v; }
    public double getPDocumentAuthentic() { return pDocumentAuthentic; }
    public void setPDocumentAuthentic(double v) { pDocumentAuthentic = v; }
    public double getPApprove() { return pApprove; }
    public void setPApprove(double v) { pApprove = v; }
    public double getPAbsent() { return pAbsent; }
    public void setPAbsent(double v) { pAbsent = v; }
    public double getPLate() { return pLate; }
    public void setPLate(double v) { pLate = v; }
    public double getPFailingGrade() { return pFailingGrade; }
    public void setPFailingGrade(double v) { pFailingGrade = v; }
    public double getPRenewalDocs() { return pRenewalDocs; }
    public void setPRenewalDocs(double v) { pRenewalDocs = v; }
    public double getMinHoursFraction() { return minHoursFraction; }
    public void setMinHoursFraction(double v) { minHoursFraction = v; }
    public int getMismatchRetryDays() { return mismatchRetryDays; }
    public void setMismatchRetryDays(int v) { mismatchRetryDays = v; }
    public long getSeed() { return seed; }
    public void setSeed(long v) { seed = v; }
}
