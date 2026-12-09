package application;

/** Did the incoming student pass the ITO scholarship exam? Pass/fail only: no cutoff was shared. */
public class ExamResult {
    private final boolean qualified;

    public ExamResult(boolean qualified) {
        this.qualified = qualified;
    }

    public boolean isQualified() { return qualified; }
}
