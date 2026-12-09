package actors;

import application.AcademicTerm;
import organisation.Office;
import scholarship.*;
import simulation.SimulationConfig;

import java.time.DayOfWeek;

/** Heads an office that hosts a scholar. One method for each of the four jobs CAAO described. */
public class OfficeHead extends Personnel {
    private Office office;

    public OfficeHead(String id, String name, String position) {
        super(id, name, position);
    }

    public void setOffice(Office office) { this.office = office; }
    public Office getOffice() { return office; }

    /** The schedule the office asks for: 3 hours every weekday starting at the office's opening time. */
    public DutySchedule requestSchedule() {
        DutySchedule s = new DutySchedule();
        DayOfWeek[] weekdays = {DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
                DayOfWeek.THURSDAY, DayOfWeek.FRIDAY};
        for (DayOfWeek d : weekdays) {
            s.add(new DutySlot(d, office.getOpenFrom(),
                    office.getOpenFrom().plusHours(SimulationConfig.DAILY_DUTY_HOURS)));
        }
        return s;
    }

    /** Student and office head discuss: does the proposed schedule fit the student's classes? */
    public boolean confirmFit(ReferralLetter r, DutySchedule proposed, ClassSchedule studentClasses) {
        return r != null && proposed.fits(studentClasses);
    }

    /** Month end: attest the DTR. */
    public void attest(DailyTimeRecord d) { d.setAttested(true); }

    /**
     * End-of-semester evaluation. Records a RECOMMENDED ACTION instead of pass/fail,
     * because CAAO said poor performance is NOT automatic termination.
     * (The thresholds are assumptions: CAAO shared no rating scale.)
     */
    public PerformanceEvaluation evaluate(StudentAssistant sa, AcademicTerm term) {
        double ratio = sa.hoursRendered(term) / SimulationConfig.REQUIRED_HOURS;
        RecommendedAction action;
        String remarks;
        if (ratio >= 0.85) { action = RecommendedAction.CONTINUE; remarks = "Met expected hours"; }
        else if (ratio >= 0.70) { action = RecommendedAction.ONE_ON_ONE; remarks = "Low attendance, talk to scholar"; }
        else if (ratio >= 0.50) { action = RecommendedAction.TRANSFER; remarks = "Poor attendance, consider another office"; }
        else { action = RecommendedAction.REFER_TO_COMMITTEE; remarks = "Persistent non-performance"; }
        return new PerformanceEvaluation(term, action == RecommendedAction.CONTINUE, remarks, action);
    }
}
