package organisation;

import application.Application;
import scholarship.StudentAssistant;
import simulation.SimulationConfig;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The scholarship as data: 21 units, 315 hours, and a slot cap (the cap is an assumption, set in config).
 * Owned by CAAO. Owns the Waitlist, HOLDS the scholars (aggregation: a scholar's record survives a rebuilt list).
 */
public class ScholarshipProgram {
    private final int slots;
    private final int tuitionUnits = SimulationConfig.TUITION_UNITS;
    private final int requiredHours = SimulationConfig.REQUIRED_HOURS;
    private final Waitlist waitlist;
    private final List<StudentAssistant> scholars = new ArrayList<>();
    private int reserved;       // approved by committee, not yet awarded at results release
    private int nextId = 1;

    public ScholarshipProgram(int slots, Waitlist waitlist) {
        this.slots = slots;
        this.waitlist = waitlist;
    }

    /** Free slot = capacity minus scholars minus approvals still waiting for results release. */
    public boolean hasSlot() { return scholars.size() + reserved < slots; }

    public void reserve() {
        if (!hasSlot()) throw new IllegalStateException("no slot to reserve");
        reserved++;
    }

    /** Results release: an approved application becomes a StudentAssistant (this is where the SA role is created). */
    public StudentAssistant award(Application a) {
        if (reserved > 0) reserved--;
        StudentAssistant sa = new StudentAssistant(String.format("SA-%04d", nextId++), a.getApplicant());
        scholars.add(sa);
        return sa;
    }

    public int getSlots() { return slots; }
    public int getTuitionUnits() { return tuitionUnits; }
    public int getRequiredHours() { return requiredHours; }
    public Waitlist getWaitlist() { return waitlist; }
    public List<StudentAssistant> getScholars() { return Collections.unmodifiableList(scholars); }
}
