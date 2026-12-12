package application;

/** One checklist item (form, report card, parents' letter, ITR, ...). Owned by an Application. */
public class DocumentRequirement {
    private final String name;
    private final boolean submitted;
    private boolean verified;
    private final boolean authentic;   // false = CAAO caught a fake / misrepresentation

    public DocumentRequirement(String name, boolean submitted, boolean authentic) {
        this.name = name;
        this.submitted = submitted;
        this.authentic = authentic;
        this.verified = false;
    }

    public String getName() { return name; }
    public boolean isSubmitted() { return submitted; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
    public boolean isAuthentic() { return authentic; }
}
