package simulation;

import simulation.events.DutyDayEvent;

/** A second OBSERVER: prints the milestone events (skips the 100 daily duty events). */
public class EventLogger implements SimulationListener {
    @Override
    public void onEvent(SimEvent e) {
        if (e instanceof DutyDayEvent) return;
        System.out.println("  [" + e.getDate() + "] " + e.getClass().getSimpleName());
    }
}
