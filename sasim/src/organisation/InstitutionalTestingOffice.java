package organisation;

public class InstitutionalTestingOffice {
    private final RandoSource random;
    private final double passRate; 

    public InstitutionalTestingOffice(RandomSource random, double passRate) {
        this.random = random;
        this.passRate = passRate;
    }
    
    public ExamResult administerExam(Student student) {
        return new ExamResult(random.bernoulli(passRate));
    }
}
