package actors;

public class OfficeHead extends Personnel {
    private Office office; 
    public OfficeHead(String id, String name, String position) { super(id, name, position); 

    }

    public void setOffice(Office office) { 
        this.office = office; 
    }
    public Office getOffice() { 
        return office; 
    }

    public DutySchedule requestSchedule(ClassSchedule availability) {
        DutySchedule s = new DutySchedule();
        for (DayOfWeek d : new DayOfWeek[]{DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
                DayOfWeek.THURSDAY, DayOfWeek.FRIDAY}) {
            s.add(new DutySlot(d, office.getOpenFrom(), office.getOpenFrom().plusHours(3)));
        }
        return s; 
    }

    public boolean confirmFit(ReferralLetter r, DutySchedule proposed) {
        return true; 
    }

    public void attest(DailyTimeRecord d) { 
        d.setAttested(true); 
    }
    public PerformanceEvaluation evaluate(StudentAssistant sa, AcademicTerm term) {
        return new PerformanceEvaluation(term, true, "placeholder", RecommendedAction.CONTINUE); 
    }
}
