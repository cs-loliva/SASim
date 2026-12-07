package scholarship;

import java.util.LocalDate;
import java.util.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Lists;

public class DailyTimeRecord {
    private final YearMonth month;
    private final List<AttendanceEntry> entries = new ArrayList<>();
    private final boolean attested;
    private LocalDate submittedOn;

    public void add(AttendanceEntry e) {
        if(entries.size() >= 31) throw new IllegalStateException("a DTR holds at most 31 entries");
            entries.add(e);
    }
    public double totalHours() {
        return 0.0; //placeholder
    }
    public YearMonth getMonth() {
        return month;
    }
    public List<AttendanceEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }
    public boolean isAttested() {
        return attested;
    }
    public void setAttested(boolean attested) {
        this.attested = attested;
    }
    public LocalDate getSubmittedOn() {
        return submittedOn;
    }
    public void setSubmittedOn(LocalDate submittedOn) {
        this.submitetdOn = submittedOn;
    }
}