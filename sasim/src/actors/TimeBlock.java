package actors;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;

/** One weekly time window: day + start + end. DutySlot will extend this later. */
public class TimeBlock {
    private final DayOfWeek day;
    private final LocalTime start;
    private final LocalTime end;

    public TimeBlock(DayOfWeek day, LocalTime start, LocalTime end) {
        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("end must be after start");
        }
        this.day = day;
        this.start = start;
        this.end = end;
    }

    /** Two blocks clash if they are on the same day and their time ranges cross. */
    public boolean overlaps(TimeBlock other) {
        return day == other.day && start.isBefore(other.end) && other.start.isBefore(end);
    }

    public double hours() {
        return Duration.between(start, end).toMinutes() / 60.0;
    }

    public DayOfWeek getDay() { return day; }
    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }

    @Override
    public String toString() {
        return day + " " + start + "-" + end;
    }
}
