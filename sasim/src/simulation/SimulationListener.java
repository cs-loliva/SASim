package simulation;

/** OBSERVER pattern: anything that wants to hear about events. The engine does not know what they do. */
public interface SimulationListener {
    void onEvent(SimEvent e);
}
