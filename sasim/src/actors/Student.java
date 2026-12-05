package actors;

public class Student extends Person {
    private final String studentNo;
    private final String program;
    private int yearLevel;
    private final AcademicRecord record;
    private final FinancialProfile finance;
    private final ClassSchedule schedule;
    
    public Student(String id, String name, String studentNo, String program, int yearLevel, AcademicREcord record, FinancialProfile finance, ClassSchedule schedule) {
        super(id, name);
        this.studentNo = studentNo;
        this.program = program;
        this.yearLevel = yearLevel;
        this.record = record;
        this.finance = finance;
        this.schedule = schedule;
    }
    
}
