package scholarship;

import application.AcademicTerm;

/** End-of-semester evaluation by the office head. Records a RECOMMENDED ACTION, not pass/fail. */
public class PerformanceEvaluation {
    private final AcademicTerm semester;
    private final boolean satisfactory;
    private final String remarks;
    private final RecommendedAction action;

    public PerformanceEvaluation(AcademicTerm semester, boolean satisfactory, String remarks,
                                 RecommendedAction action) {
        this.semester = semester;
        this.satisfactory = satisfactory;
        this.remarks = remarks;
        this.action = action;
    }

    public AcademicTerm getSemester() { return semester; }
    public boolean isSatisfactory() { return satisfactory; }
    public String getRemarks() { return remarks; }
    public RecommendedAction getAction() { return action; }
}
