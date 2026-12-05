package application;

public class DocumentRequirement {
    private final String name;
    private final boolean submitted;
    private boolean verified;
    private final boolean authentic;

    public DocumentRequirement(String name, boolean submitted, boolean verified, boolean authentic) {
        this.name = name;
        this.submitted = submitted;
        this.verified = verified;
        this.authentic = authentic;
    }

    public String getName() {
        return name;
    }
    public boolean isSubmitted() {
        return submitted;
    }
    public boolean isVerified() {
        return verified;
    }
    public void setVerified(boolean verified) {
        this.verified = verified;
    }
    public boolean isAuthentic() {
        return authentic;
    }
}
