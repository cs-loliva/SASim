package organisation;

import application.Application;
import patterns.WaitlistPolicy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Qualified applicants who do not fit right now are waitlisted, not rejected.
 * The ORDER rule was not shared, so a WaitlistPolicy decides (first come first served by default).
 */
public class Waitlist {
    private final List<Application> queue = new ArrayList<>();
    private final WaitlistPolicy policy;

    public Waitlist(WaitlistPolicy policy) { this.policy = policy; }

    public void enqueue(Application a) { queue.add(a); }

    /** Removes and returns whoever the policy picks next, or null if empty. */
    public Application promote() {
        Application next = policy.next(this);
        if (next != null) queue.remove(next);
        return next;
    }

    public int size() { return queue.size(); }
    public boolean isEmpty() { return queue.isEmpty(); }
    public List<Application> getQueue() { return Collections.unmodifiableList(queue); }
}
