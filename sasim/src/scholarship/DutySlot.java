package scholarship;

import actors.TimeBlock;

import java.time.DayOfWeek;
import java.time.LocalTime;

/** One duty window. Extends TimeBlock, so duty and class blocks share the SAME overlaps() check. */
public class DutySlot extends TimeBlock {
    public DutySlot(DayOfWeek day, LocalTime start, LocalTime end) {
        super(day, start, end);
    }
}
