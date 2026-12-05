package actors;

public class TimeBlock {
    private final DayOfWeek day;
    private final LocalTime start;
    private final LocalTime end;

    public TimeBlock(DayOfWeek day, LocalTime start, LocalTime end) {
        this.day = day;
        this.start = start;
        this.end = end;
    }

    public boolean overlaps(TimeBlock other) {
        return false;
    }

    public double hours() {
        return Duration.between(start, end).toMinutes() / 60.0;
    }
    public DayOfWeek getDay() {
        return day;
    }
    public LocalTime getStart() {
        return start;
    }
    public LocalTime getEnd() {
        return end;
    }
    @Override 
    //
}
