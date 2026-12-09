package simulation;

import actors.CAAOStaff;
import actors.OfficeHead;
import application.AcademicTerm;
import organisation.*;
import patterns.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Builds a fresh university for each scenario and runs it. Same seed + different strategies = a fair comparison
 * that shows how much the UNKNOWN CAAO rules could matter.
 */
public class Main {

    /** Runs one full simulation and returns its metrics. */
    static MetricsCollector runScenario(String label, SimulationConfig cfg,
                                        boolean stochasticCommittee, boolean scheduleFit, boolean verbose) {
        RandomSource random = new RandomSource(cfg.getSeed());
        AcademicCalendar calendar = AcademicCalendar.defaultCalendar();

        // --- strategies chosen for this scenario
        DecisionPolicy policy = stochasticCommittee
                ? new StochasticCommitteePolicy(cfg.getPApprove(), random) : new NeedFirstPolicy();
        AssignmentStrategy matching = scheduleFit ? new ScheduleFitMatching() : new FirstAvailableMatching();

        // --- build the university
        InstitutionalTestingOffice ito = new InstitutionalTestingOffice(random, cfg.getPExamPass());
        ScholarshipProgram program = new ScholarshipProgram(cfg.getScholarSlots(), new Waitlist(new FifoWaitlist()));
        List<CAAOStaff> staff = List.of(new CAAOStaff("T1", "Staff A", "Scholarship officer"),
                new CAAOStaff("T2", "Staff B", "Scholarship officer"));
        CAAO caao = new CAAO(staff, program, matching);
        University uni = new University(caao, ito, new ScholarshipCommittee(policy), buildOffices());

        AcademicTerm term = new AcademicTerm("2027-2028", 1);
        SimulationEngine engine = new SimulationEngine(uni, new SyntheticApplicantFactory(random, cfg, ito, term),
                new StochasticAttendanceModel(cfg.getPAbsent(), cfg.getPLate(), random), random, calendar);

        MetricsCollector metrics = new MetricsCollector(uni);
        metrics.setSemesterStart(calendar.getSemesterStart());
        engine.subscribe(metrics);
        if (verbose) engine.subscribe(new EventLogger());

        engine.run(cfg);
        System.out.println("=== " + label + " ===");
        System.out.print(metrics.report());
        System.out.println();
        return metrics;
    }

    /** 14 departments, 199 slots in total. Some open mornings, some afternoons, three need a specific program. */
    static List<Office> buildOffices() {
        Object[][] spec = {
                {"Registrar", 15, 8, null}, {"Library", 15, 13, null}, {"IT Office", 14, 12, Set.of("BS CS", "BS IT")},
                {"Research Center", 14, 13, null}, {"Guidance", 14, 9, null}, {"Admissions", 14, 8, null},
                {"Athletics", 14, 14, null}, {"Chemistry Lab", 14, 13, Set.of("BS Bio")},
                {"Computer Lab", 14, 12, Set.of("BS CS", "BS IT")}, {"Psychology Lab", 14, 9, Set.of("BS Psych")},
                {"Campus Ministry", 14, 14, null}, {"Student Affairs", 14, 8, null},
                {"Finance Office", 15, 12, null}, {"Communications", 14, 9, null}};
        List<Office> offices = new ArrayList<>();
        int n = 1;
        for (Object[] s : spec) {
            @SuppressWarnings("unchecked")
            Set<String> skills = s[3] == null ? Set.of() : (Set<String>) s[3];
            OfficeHead head = new OfficeHead("H" + n++, "Head of " + s[0], "Office head");
            offices.add(new Department((String) s[0], (Integer) s[1], skills, head, LocalTime.of((Integer) s[2], 0)));
        }
        return offices;
    }

    public static void main(String[] args) {
        SimulationConfig cfg = new SimulationConfig();

        System.out.println("##### 1. One full run with the event log (NeedFirst + ScheduleFit)");
        runScenario("Baseline", cfg, false, true, true);

        System.out.println("##### 2. Same seed again: results must be identical");
        MetricsCollector again = runScenario("Baseline (repeat)", cfg, false, true, false);

        System.out.println("##### 3. Swap ONE unknown rule at a time (same seed)");
        runScenario("Committee policy: Stochastic (p=0.60)", cfg, true, true, false);
        runScenario("Placement: FirstAvailable (ignores schedules)", cfg, false, false, false);
    }
}
