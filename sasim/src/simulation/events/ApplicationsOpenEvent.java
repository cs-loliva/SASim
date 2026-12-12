package simulation.events;

import application.Application;
import application.ApplicantType;
import organisation.CAAO;
import simulation.SimEvent;
import simulation.SimulationConfig;
import simulation.SimulationEngine;

import java.time.LocalDate;

/** The factory makes the applicants, CAAO opens the window and receives their applications. */
public class ApplicationsOpenEvent extends SimEvent {
    public ApplicationsOpenEvent(LocalDate date) { super(date); }

    @Override
    public void execute(SimulationEngine eng) {
        CAAO caao = eng.getUniversity().getCaao();
        SimulationConfig cfg = eng.getConfig();
        caao.openApplications();
        for (int i = 0; i < cfg.getIncomingApplicants(); i++) submit(eng, caao, ApplicantType.INCOMING);
        for (int i = 0; i < cfg.getContinuingApplicants(); i++) submit(eng, caao, ApplicantType.CONTINUING);
    }

    private void submit(SimulationEngine eng, CAAO caao, ApplicantType type) {
        Application a = eng.getApplicantFactory().create(type);
        a.submit(date);
        caao.receive(a);
    }
}
