package simulation;

import java.util.Comparator;
import java.util.PriorityQueue;

/** Upcoming events sorted by date, so the engine always grabs the earliest one. */
public class EventQueue {
    private final PriorityQueue<SimEvent> events = new PriorityQueue<>(
            Comparator.comparing(SimEvent::getDate)
                    .thenComparingInt(SimEvent::priority)
                    .thenComparingLong(SimEvent::getSeq));
    private long counter = 0;

    public void push(SimEvent e) { e.setSeq(counter++); events.add(e); }
    public SimEvent poll() { return events.poll(); }
    public boolean isEmpty() { return events.isEmpty(); }
    public int size() { return events.size(); }
}
