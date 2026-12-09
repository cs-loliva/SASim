package patterns;

import actors.*;
import application.*;
import organisation.InstitutionalTestingOffice;
import simulation.RandomSource;
import simulation.SimulationConfig;

import java.time.DayOfWeek;
import java.time.LocalTime;

/** Builds FAKE applicants (no real student data, Data Privacy Act RA 10173): student, records, timetable, documents. */
public class SyntheticApplicantFactory implements ApplicantFactory {
    private static final String[] PROGRAMS = {"BS CS", "BS IT", "BS Psych", "AB Comm", "BS Bio", "BS Accountancy"};
    private static final DayOfWeek[] WEEKDAYS = {DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY};

    private final RandomSource random;
    private final SimulationConfig cfg;
    private final InstitutionalTestingOffice ito;
    private final AcademicTerm term;
    private int counter = 0;

    public SyntheticApplicantFactory(RandomSource random, SimulationConfig cfg,
                                     InstitutionalTestingOffice ito, AcademicTerm term) {
        this.random = random;
        this.cfg = cfg;
        this.ito = ito;
        this.term = term;
    }

    @Override
    public Application create(ApplicantType type) {
        counter++;
        Student s = makeStudent(type);
        String appId = String.format("APP-%04d", counter);
        Application a;
        String[] docs;
        if (type == ApplicantType.INCOMING) {
            a = new IncomingApplication(appId, s, term, ito.administerExam(s));
            docs = new String[]{"Application form", "Grade 12 record", "Parents' letter", "ITR or indigency certificate"};
        } else {
            a = new ContinuingApplication(appId, s, term);
            docs = new String[]{"Application form", "Report card", "Parents' letter", "ITR or indigency certificate"};
        }
        for (String name : docs) {
            a.addDocument(new DocumentRequirement(name,
                    random.bernoulli(cfg.getPDocumentSubmitted()),
                    random.bernoulli(cfg.getPDocumentAuthentic())));
        }
        return a;
    }

    private Student makeStudent(ApplicantType type) {
        boolean incoming = type == ApplicantType.INCOMING;
        double qpi = clamp(random.gaussian(incoming ? 3.2 : 2.9, incoming ? 0.4 : 0.6), 1.0, 4.0);
        qpi = Math.round(qpi * 100) / 100.0;
        AcademicRecord record = new AcademicRecord(qpi, random.bernoulli(0.06), random.bernoulli(0.02), random.bernoulli(0.04));
        int need = (int) clamp(Math.round(random.gaussian(3, 1.1)), 1, 5);
        FinancialProfile finance = new FinancialProfile(true, need);
        String id = String.format("S%04d", counter);
        return new Student(id, "Student " + counter, "2026-" + id,
                PROGRAMS[random.nextInt(PROGRAMS.length)], incoming ? 1 : 2 + random.nextInt(3),
                record, finance, makeTimetable());
    }

    /** Morning students have classes 8-12, afternoon students 13-17, on about 70% of weekdays. */
    private ClassSchedule makeTimetable() {
        ClassSchedule sched = new ClassSchedule();
        boolean morning = random.bernoulli(0.5);
        for (DayOfWeek day : WEEKDAYS) {
            if (random.bernoulli(0.7)) {
                int start = (morning ? 8 : 13) + random.nextInt(2);
                int len = 2 + random.nextInt(2);
                sched.add(new TimeBlock(day, LocalTime.of(start, 0), LocalTime.of(start + len, 0)));
            }
        }
        return sched;
    }

    private static double clamp(double v, double lo, double hi) { return Math.max(lo, Math.min(hi, v)); }
}
