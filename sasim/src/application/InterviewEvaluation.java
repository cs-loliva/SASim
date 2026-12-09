package application;

/** CAAO's interview criteria, each a Rating. Owned by an Application (zero or one). */
public class InterviewEvaluation {
    private final Rating academicReadiness;
    private final Rating communication;
    private final Rating softSkills;
    private final Rating commitment;
    private final Rating financialNeed;
    private final String notes;

    public InterviewEvaluation(Rating academicReadiness, Rating communication, Rating softSkills,
                               Rating commitment, Rating financialNeed, String notes) {
        this.academicReadiness = academicReadiness;
        this.communication = communication;
        this.softSkills = softSkills;
        this.commitment = commitment;
        this.financialNeed = financialNeed;
        this.notes = notes;
    }

    public Rating getAcademicReadiness() { return academicReadiness; }
    public Rating getCommunication() { return communication; }
    public Rating getSoftSkills() { return softSkills; }
    public Rating getCommitment() { return commitment; }
    public Rating getFinancialNeed() { return financialNeed; }
    public String getNotes() { return notes; }
}
