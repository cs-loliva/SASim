package scholarship;

import actors.ClassSchedule;
import simulation.SimulationConfig;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** What the office head asks for. Must fit the student's classes. Owned by an Assignment. */
public class DutySchedule {
    private final int hoursPerDay = SimulationConfig.DAILY_DUTY_HOURS;
    private boolean approved;
    private final List<DutySlot> slots = new ArrayList<>();

    public void add(DutySlot s) { slots.add(s); }

    public double weeklyHours() {
        double sum = 0;
        for (DutySlot s : slots) sum += s.hours();
        return sum;
    }

    /** Does every duty slot avoid every class block? */
    public boolean fits(ClassSchedule c) {
        for (DutySlot s : slots) {
            if (c.conflictsWith(s)) return false;
        }
        return true;
    }

    /** The slot for a weekday, or null if the scholar has no duty that day. */
    public DutySlot slotOn(DayOfWeek day) {
        for (DutySlot s : slots) {
            if (s.getDay() == day) return s;
        }
        return null;
    }

    public int getHoursPerDay() { return hoursPerDay; }
    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public List<DutySlot> getSlots() { return Collections.unmodifiableList(slots); }
}
