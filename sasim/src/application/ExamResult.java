package application;

public class ExamResult {
    private final boolean qualified;

    public ExamResult(boolean qualified) {
        this.qualified = qualified;
    }

    public boolean isQualified() {
        return qualified;
    }
}
