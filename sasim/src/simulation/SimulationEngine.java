package simulation;

import organisation.University;
import patterns.ApplicantFactory;
import patterns.AttendanceModel;
import simulation.events.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

/**
 * DISCRETE-EVENT engine: it jumps from event to event instead of ticking every minute.
 * Loop: take the earliest event -> move the clock -> run it -> tell the listeners.
 */
public class SimulationEngine {
    private final SimulationClock clock;
    private final EventQueue queue = new EventQueue();
    private final List<SimulationListener> listeners = new ArrayList<>();
    private final University university;
    private final ApplicantFactory applicantFactory;
    private final AttendanceModel attendanceModel;
    private final RandomSource random;
    private SimulationConfig cfg;

    public SimulationEngine(University university, ApplicantFactory applicantFactory,
                            AttendanceModel attendanceModel, RandomSource random,
                            AcademicCalendar calendar) {
        this.university = university;
        this.applicantFactory = applicantFactory;
        this.attendanceModel = attendanceModel;
        this.random = random;
        this.clock = new SimulationClock(calendar);
    }

    public void run(SimulationConfig cfg) {
        this.cfg = cfg;
        AcademicCalendar c = clock.getCalendar();
        schedule(new ApplicationsOpenEvent(c.getApplicationsOpen()));
        schedule(new DeadlineEvent(c.getDeadline()));
        schedule(new CommitteeSessionEvent(c.getDeadline().plusDays(14)));
        schedule(new ResultsReleaseEvent(c.getResultsRelease()));
        for (LocalDate d = c.getSemesterStart(); !d.isAfter(c.getSemesterEnd()); d = d.plusDays(1)) {
            if (c.isDutyDay(d)) schedule(new DutyDayEvent(d));
        }
        for (YearMonth m = YearMonth.from(c.getSemesterStart());
             !m.isAfter(YearMonth.from(c.getSemesterEnd())); m = m.plusMonths(1)) {
            LocalDate end = m.atEndOfMonth();
            if (end.isAfter(c.getSemesterEnd())) end = c.getSemesterEnd();
            schedule(new MonthEndEvent(end));
        }
        schedule(new SemesterEndEvent(c.getSemesterEnd()));

        while (!queue.isEmpty()) {
            SimEvent e = queue.poll();
            clock.advanceTo(e.getDate());
            e.execute(this);
            publish(e);
        }
    }

    public void schedule(SimEvent e) { queue.push(e); }
    public void subscribe(SimulationListener l) { listeners.add(l); }

    private void publish(SimEvent e) {
        for (SimulationListener l : listeners) l.onEvent(e);
    }

    public SimulationClock getClock() { return clock; }
    public SimulationConfig getConfig() { return cfg; }
    public University getUniversity() { return university; }
    public ApplicantFactory getApplicantFactory() { return applicantFactory; }
    public AttendanceModel getAttendanceModel() { return attendanceModel; }
    public RandomSource getRandom() { return random; }
    public AcademicCalendar getCalendar() { return clock.getCalendar(); }
}
