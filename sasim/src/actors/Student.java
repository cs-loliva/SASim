package actors;

/**
 * A student. Owns an AcademicRecord, FinancialProfile and ClassSchedule (composition):
 * if the simulated student is removed, those go too.
 * Being a scholar is NOT a subclass of Student; it will be a separate StudentAssistant
 * "role" linked to a Student, because a scholar can lose the scholarship and still be a student.
 */
public class Student extends Person {
    private final String studentNo;
    private final String program;
    private final int yearLevel;
    private AcademicRecord record;
    private final FinancialProfile finance;
    private final ClassSchedule schedule;

    public Student(String id, String name, String studentNo, String program, int yearLevel,
                   AcademicRecord record, FinancialProfile finance, ClassSchedule schedule) {
        super(id, name);
        this.studentNo = studentNo;
        this.program = program;
        this.yearLevel = yearLevel;
        this.record = record;
        this.finance = finance;
        this.schedule = schedule;
    }

    /** Passes the timetable to office matching. */
    public ClassSchedule availability() { return schedule; }

    /** A new term brings new grades. */
    public void updateRecord(AcademicRecord newRecord) { this.record = newRecord; }

    public String getStudentNo() { return studentNo; }
    public String getProgram() { return program; }
    public int getYearLevel() { return yearLevel; }
    public AcademicRecord getRecord() { return record; }
    public FinancialProfile getFinance() { return finance; }
}
