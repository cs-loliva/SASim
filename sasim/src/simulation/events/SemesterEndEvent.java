package simulation.events;

import actors.AcademicRecord;
import actors.Student;
import application.AcademicTerm;
import application.RenewalApplication;
import organisation.CAAO;
import organisation.ScholarshipCommittee;
import scholarship.*;
import simulation.RandomSource;
import simulation.SimEvent;
import simulation.SimulationConfig;
import simulation.SimulationEngine;

import java.time.LocalDate;

/** Office heads evaluate, new grades arrive, scholars apply to renew, the committee decides, states change. */
public class SemesterEndEvent extends SimEvent {
    public SemesterEndEvent(LocalDate date) { super(date); }

    @Override public int priority() { return 20; }      // after the last month-end

    @Override
    public void execute(SimulationEngine eng) {
        CAAO caao = eng.getUniversity().getCaao();
        ScholarshipCommittee committee = eng.getUniversity().getCommittee();
        SimulationConfig cfg = eng.getConfig();
        RandomSource random = eng.getRandom();
        AcademicTerm term = new AcademicTerm("2027-2028", 1);
        int n = 0;

        for (StudentAssistant sa : caao.getProgram().getScholars()) {
            sa.getState().onSemesterEnd(sa);                                // Active -> ForRenewal (others ignore)
            if (!(sa.getState() instanceof ForRenewal)) continue;

            // 1. Office head evaluates
            PerformanceEvaluation eval = sa.getAssignment().getOffice().getHead().evaluate(sa, term);
            sa.addEvaluation(eval);

            // 2. New grades for next term
            Student st = sa.getStudent();
            AcademicRecord old = st.getRecord();
            double qpi = Math.max(1.0, Math.min(4.0, old.getQpi() + random.gaussian(0, 0.25)));
            st.updateRecord(new AcademicRecord(Math.round(qpi * 100) / 100.0,
                    random.bernoulli(cfg.getPFailingGrade()), random.bernoulli(0.02), random.bernoulli(0.03)));

            // 3. Renewal application
            RenewalApplication r = new RenewalApplication(String.format("REN-%04d", ++n), st, term, sa,
                    SimulationConfig.REQUIRED_HOURS * cfg.getMinHoursFraction());
            r.setMatriculationSubmitted(random.bernoulli(cfg.getPRenewalDocs()));
            r.setNextScheduleApproved(random.bernoulli(cfg.getPRenewalDocs()));
            r.submit(date);

            // 4. Committee decides; the scholar's state reacts
            boolean referred = eval.getAction() == RecommendedAction.REFER_TO_COMMITTEE;
            var decision = committee.decideRenewal(r, referred, date);
            sa.getState().onCommitteeDecision(sa, decision);

            // 5. Follow-up
            if (sa.getState() instanceof Terminated) {
                sa.getAssignment().getOffice().releaseSlot();
                sa.getAssignment().setStatus(AssignmentStatus.ENDED);
            } else if (eval.getAction() == RecommendedAction.TRANSFER) {
                caao.transferScholar(sa, eng.getUniversity().getOffices(), date);
            }
        }
    }
}
