package actors;

/**
 * SIMULATED financial data (never real: Data Privacy Act, RA 10173).
 * CAAO gave no income cutoff, so need is a 1-5 scale that is an assumption.
 */
public class FinancialProfile {
    private final boolean documentsVerified;
    private final int needLevel;   // 1 = low need ... 5 = highest need

    public FinancialProfile(boolean documentsVerified, int needLevel) {
        if (needLevel < 1 || needLevel > 5) {
            throw new IllegalArgumentException("needLevel must be 1-5");
        }
        this.documentsVerified = documentsVerified;
        this.needLevel = needLevel;
    }

    public boolean isDocumentsVerified() { return documentsVerified; }
    public int getNeedLevel() { return needLevel; }
}
