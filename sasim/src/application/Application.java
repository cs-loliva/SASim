package application;

import actors.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * One student's request for one term, from submission to decision.
 *
 * ABSTRACT because there is no "generic" applicant: every application is incoming,
 * continuing or a renewal. Each subclass answers isEligible() in its own way, so the
 * committee can just call isEligible() without caring which type it holds (POLYMORPHISM).
 */
public abstract class Application {
    protected final String appId;
    protected final Student applicant;
    protected final AcademicTerm term;
    protected ApplicationStatus status;          // null until submit() is called
    protected LocalDate dateSubmitted;
    protected final List<DocumentRequirement> documents = new ArrayList<>();
    protected InterviewEvaluation interview;     // zero or one
    protected CommitteeDecision decision;        // zero or one

    protected Application(String appId, Student applicant, AcademicTerm term) {
        this.appId = appId;
        this.applicant = applicant;
        this.term = term;
    }

    /** Each subclass defines its own eligibility rule. */
    public abstract boolean isEligible();

    public void addDocument(DocumentRequirement d) {
        documents.add(d);
    }

    /** Complete = there are documents and every one was submitted. */
    public boolean isComplete() {
        if (documents.isEmpty()) return false;
        for (DocumentRequirement d : documents) {
            if (!d.isSubmitted()) return false;
        }
        return true;
    }

    public void submit(LocalDate today) {
        if (status != null) {
            throw new IllegalStateException(appId + " was already submitted");
        }
        this.dateSubmitted = today;
        this.status = ApplicationStatus.SUBMITTED;
    }

    /** Moves to the next status, but REFUSES illegal jumps (e.g. SUBMITTED straight to APPROVED). */
    public void transitionTo(ApplicationStatus next) {
        if (status == null) {
            throw new IllegalStateException(appId + " has not been submitted yet");
        }
        if (!status.canMoveTo(next)) {
            throw new IllegalStateException(
                    appId + ": illegal move " + status + " -> " + next);
        }
        this.status = next;
    }

    public void setInterview(InterviewEvaluation interview) { this.interview = interview; }
    public void setDecision(CommitteeDecision decision) { this.decision = decision; }

    public String getAppId() { return appId; }
    public Student getApplicant() { return applicant; }
    public AcademicTerm getTerm() { return term; }
    public ApplicationStatus getStatus() { return status; }
    public LocalDate getDateSubmitted() { return dateSubmitted; }
    public List<DocumentRequirement> getDocuments() { return Collections.unmodifiableList(documents); }
    public InterviewEvaluation getInterview() { return interview; }
    public CommitteeDecision getDecision() { return decision; }
}
