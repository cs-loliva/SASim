package actors;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A student's weekly class timetable, stored as TimeBlocks. Owned by Student. */
public class ClassSchedule {
    private final List<TimeBlock> blocks = new ArrayList<>();

    public void add(TimeBlock b) { blocks.add(b); }

    /** Does a proposed block clash with any class? (schedule mismatch delays placement) */
    public boolean conflictsWith(TimeBlock t) {
        for (TimeBlock b : blocks) {
            if (b.overlaps(t)) return true;
        }
        return false;
    }

    public List<TimeBlock> getBlocks() { return Collections.unmodifiableList(blocks); }
}
