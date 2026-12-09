package patterns;

import application.Application;
import organisation.Waitlist;

/** First come, first served. No assumption about need. */
public class FifoWaitlist implements WaitlistPolicy {
    @Override
    public Application next(Waitlist w) {
        return w.getQueue().isEmpty() ? null : w.getQueue().get(0);
    }
}
