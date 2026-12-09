package scholarship;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * How CAAO tracks the 315 hours: entries each duty day -> office head attests at month end
 * -> scholar submits to CAAO. Owned by a StudentAssistant; owns its entries.
 */
public class DailyTimeRecord {
    private final YearMonth month;
    private final List<AttendanceEntry> entries = new ArrayList<>();
    private boolean attested;
    private LocalDate submittedOn;

    public DailyTimeRecord(YearMonth month) { this.month = month; }

    public void add(AttendanceEntry e) {
        if (entries.size() >= 31) throw new IllegalStateException("a DTR holds at most 31 entries");
        entries.add(e);
    }

    public double totalHours() {
        double sum = 0;
        for (AttendanceEntry e : entries) sum += e.hours();
        return sum;
    }

    public YearMonth getMonth() { return month; }
    public List<AttendanceEntry> getEntries() { return Collections.unmodifiableList(entries); }
    public boolean isAttested() { return attested; }
    public void setAttested(boolean attested) { this.attested = attested; }
    public LocalDate getSubmittedOn() { return submittedOn; }
    public void setSubmittedOn(LocalDate submittedOn) { this.submittedOn = submittedOn; }
}
