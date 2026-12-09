package simulation.events;

import application.Application;
import application.ApplicationStatus;
import organisation.CAAO;
import organisation.ScholarshipCommittee;
import simulation.SimEvent;
import simulation.SimulationEngine;

import java.time.LocalDate;
import java.util.List;

/** The committee decides each eligible application through its DecisionPolicy. */
public class CommitteeSessionEvent extends SimEvent {
    public CommitteeSessionEvent(LocalDate date) { super(date); }

    @Override
    public void execute(SimulationEngine eng) {
        CAAO caao = eng.getUniversity().getCaao();
        ScholarshipCommittee committee = eng.getUniversity().getCommittee();
        List<Application> pool = committee.order(caao.applicationsWithStatus(ApplicationStatus.FOR_INTERVIEW));
        for (Application a : pool) {
            committee.decide(a, caao.getProgram(), date);
        }
    }
}
