package organisation;

import actors.OfficeHead;

import java.time.LocalTime;
import java.util.Collections;
import java.util.Set;

/**
 * Any unit that can host a scholar. ABSTRACT: it is always a specific kind (Department, ...).
 * Keeps what every host has: name, slots, skills, head, and the time it opens.
 */
public abstract class Office {
    protected final String name;
    protected int availableSlots;
    protected final Set<String> requiredSkills;   // matched against the student's program; empty = open to all
    protected final OfficeHead head;
    protected final LocalTime openFrom;

    protected Office(String name, int availableSlots, Set<String> requiredSkills,
                     OfficeHead head, LocalTime openFrom) {
        this.name = name;
        this.availableSlots = availableSlots;
        this.requiredSkills = requiredSkills;
        this.head = head;
        this.openFrom = openFrom;
    }

    /** Called once by the Department constructor so the head knows its office. */
    protected final void linkHead() { head.setOffice(this); }

    public boolean hasOpening() { return availableSlots > 0; }

    public boolean acceptsProgram(String program) {
        return requiredSkills.isEmpty() || requiredSkills.contains(program);
    }

    public void takeSlot() {
        if (availableSlots <= 0) throw new IllegalStateException(name + " has no opening");
        availableSlots--;
    }

    public void releaseSlot() { availableSlots++; }

    public String getName() { return name; }
    public int getAvailableSlots() { return availableSlots; }
    public Set<String> getRequiredSkills() { return Collections.unmodifiableSet(requiredSkills); }
    public OfficeHead getHead() { return head; }
    public LocalTime getOpenFrom() { return openFrom; }
}
