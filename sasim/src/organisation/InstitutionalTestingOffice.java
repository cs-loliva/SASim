package organisation;

import actors.Student;
import application.ExamResult;
import simulation.RandomSource;

/** Gives incoming frosh the scholarship exam (separate from the entrance exam). Cutoff unknown, so just pass/fail. */
public class InstitutionalTestingOffice {
    private final RandomSource random;
    private final double passRate;       // assumption

    public InstitutionalTestingOffice(RandomSource random, double passRate) {
        this.random = random;
        this.passRate = passRate;
    }

    public ExamResult administerExam(Student s) {
        return new ExamResult(random.bernoulli(passRate));
    }
}
