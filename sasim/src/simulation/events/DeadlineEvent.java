package simulation.events;

import application.Application;
import organisation.CAAO;
import simulation.SimEvent;
import simulation.SimulationEngine;

import java.time.LocalDate;

/** Submissions close. CAAO screens everything: incomplete ones become INCOMPLETE_REQUIREMENTS. */
public class DeadlineEvent extends SimEvent {
    public DeadlineEvent(LocalDate date) { super(date); }

    @Override
    public void execute(SimulationEngine eng) {
        CAAO caao = eng.getUniversity().getCaao();
        for (Application a : caao.getReceived()) {
            caao.processAtDeadline(a, eng.getRandom());
        }
    }
}
