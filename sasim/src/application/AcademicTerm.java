package application;

/** One semester, e.g. "2026-2027, semester 1". Immutable: it never changes after creation. */
public final class AcademicTerm {
    private final String schoolYear;
    private final int semester;

    public AcademicTerm(String schoolYear, int semester) {
        if (semester < 1 || semester > 2) {
            throw new IllegalArgumentException("semester must be 1 or 2");
        }
        this.schoolYear = schoolYear;
        this.semester = semester;
    }

    public String getSchoolYear() { return schoolYear; }
    public int getSemester() { return semester; }

    @Override
    public String toString() {
        return schoolYear + " sem " + semester;
    }
}
