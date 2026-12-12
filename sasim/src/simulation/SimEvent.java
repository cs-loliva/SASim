package simulation;

import java.time.LocalDate;

/**
 * Parent of every event. ABSTRACT: the parent only knows its date; each subclass
 * writes its own execute(). A new kind of event = a new class; the engine never changes.
 */
public abstract class SimEvent {
    protected final LocalDate date;
    private long seq;                        // set by EventQueue to keep same-day events in insert order

    protected SimEvent(LocalDate date) { this.date = date; }

    public abstract void execute(SimulationEngine eng);

    /** Tie-break for events on the same date (lower runs first). */
    public int priority() { return 0; }

    public LocalDate getDate() { return date; }
    long getSeq() { return seq; }
    void setSeq(long seq) { this.seq = seq; }
}
