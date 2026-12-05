package actors;

public  CAAOStaff(String id, String name, String position) {
    super(id, name, position);
}

public boolean screen(Application application) {
    return application.isComplete();
}

public boolean verify(DocumentRequirement document) {
    return document.isSubmitted();
}

public ReferralLetter issueReferral(StudentAssistant sa, LocalDate today) {
    return new ReferralLetter(today, this, sa);
}


