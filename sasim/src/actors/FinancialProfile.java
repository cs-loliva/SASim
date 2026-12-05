package actors;

public class FinancialProfile {
    private final boolean documentsVerified;
    private final int needLEvel;
    private FinancialPRofile(boolean documentsVerified, int needLevel) {
        this.documentsVerified = documentsVerified;
        this.needLevel = needLevel;
    }

    public boolean isDocumentsVerified() {
        return documentsVerified;
    }
    public int getNeedLevel() {
        return needLevel;
    }
}
