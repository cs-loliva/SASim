package patterns;

import application.Application;
import organisation.Waitlist;

/** STRATEGY: who gets the next open slot? CAAO said waitlisted applicants may be prioritised but not how. */
public interface WaitlistPolicy {
    Application next(Waitlist w);
}
