package simulation;

import application.Application;
import application.ApplicationStatus;
import organisation.CAAO;
import organisation.ScholarshipProgram;
import organisation.University;
import scholarship.*;

import java.util.EnumMap;
import java.util.Map;

/**
 * OBSERVER: listens to events and turns them into demo numbers. The engine does not know what is measured,
 * so measuring stays separate from simulating.
 */
public class MetricsCollector implements SimulationListener {
    private final University university;
    private final Map<String, Integer> eventCounts = new java.util.TreeMap<>();

    // The five headline metrics
    private double awardRate;
    private double retentionRate;
    private double avgHoursRendered;
    private int waitlistLength;
    private double placementDelayDays;

    // Supporting counts
    private int received, incomplete, notAccepted, notQualified, decided, awarded, placed, unplaced,
            mismatches, renewed, terminated, transfers;
    private final Map<ApplicationStatus, Integer> statusCounts = new EnumMap<>(ApplicationStatus.class);

    public MetricsCollector(University university) { this.university = university; }

    @Override
    public void onEvent(SimEvent e) {
        eventCounts.merge(e.getClass().getSimpleName(), 1, Integer::sum);
        if (e instanceof simulation.events.SemesterEndEvent) compute();
    }

    private void compute() {
        CAAO caao = university.getCaao();
        ScholarshipProgram program = caao.getProgram();

        received = caao.getReceived().size();
        for (Application a : caao.getReceived()) {
            statusCounts.merge(a.getStatus(), 1, Integer::sum);
            if (a.getDecision() != null) decided++;
        }
        incomplete = statusCounts.getOrDefault(ApplicationStatus.INCOMPLETE_REQUIREMENTS, 0);
        notAccepted = statusCounts.getOrDefault(ApplicationStatus.NOT_ACCEPTED, 0);
        notQualified = statusCounts.getOrDefault(ApplicationStatus.NOT_QUALIFIED, 0);

        awarded = program.getScholars().size();
        awardRate = decided == 0 ? 0 : (double) awarded / decided;
        waitlistLength = program.getWaitlist().size();
        mismatches = caao.getMismatchCount();

        double hours = 0, delay = 0;
        for (StudentAssistant sa : program.getScholars()) {
            if (sa.getFirstDutyDate() != null) {
                placed++;
                hours += sa.hoursRendered(null);
                delay += java.time.temporal.ChronoUnit.DAYS.between(
                        semesterStart, sa.getFirstDutyDate());
            }
            if (sa.getState() instanceof Active) renewed++;
            if (sa.getState() instanceof Terminated) terminated++;
            if (sa.getAssignmentHistory().stream().anyMatch(x -> x.getStatus() == AssignmentStatus.TRANSFERRED)) transfers++;
        }
        unplaced = awarded - placed;
        avgHoursRendered = placed == 0 ? 0 : hours / placed;
        placementDelayDays = placed == 0 ? 0 : delay / placed;
        int evaluated = renewed + terminated;
        retentionRate = evaluated == 0 ? 0 : (double) renewed / evaluated;
    }

    private java.time.LocalDate semesterStart;
    public void setSemesterStart(java.time.LocalDate d) { this.semesterStart = d; }

    public String report() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Applications received        : %d%n", received));
        sb.append(String.format("  incomplete / not accepted  : %d / %d%n", incomplete, notAccepted));
        sb.append(String.format("  not qualified (eligibility): %d%n", notQualified));
        sb.append(String.format("  decided by committee       : %d%n", decided));
        sb.append(String.format("Scholars awarded             : %d%n", awarded));
        sb.append(String.format("Award rate (of decided)      : %.1f%%%n", awardRate * 100));
        sb.append(String.format("Waitlist length              : %d%n", waitlistLength));
        sb.append(String.format("Placed on duty / unplaced    : %d / %d%n", placed, unplaced));
        sb.append(String.format("Schedule mismatches          : %d%n", mismatches));
        sb.append(String.format("Avg placement delay (days)   : %.1f%n", placementDelayDays));
        sb.append(String.format("Avg hours rendered           : %.1f of %d%n", avgHoursRendered, SimulationConfig.REQUIRED_HOURS));
        sb.append(String.format("Renewed / terminated         : %d / %d%n", renewed, terminated));
        sb.append(String.format("Retention rate               : %.1f%%%n", retentionRate * 100));
        sb.append(String.format("Transfers                    : %d%n", transfers));
        return sb.toString();
    }

    public double getAwardRate() { return awardRate; }
    public double getRetentionRate() { return retentionRate; }
    public double getAvgHoursRendered() { return avgHoursRendered; }
    public int getWaitlistLength() { return waitlistLength; }
    public double getPlacementDelayDays() { return placementDelayDays; }
    public int getAwarded() { return awarded; }
    public int getUnplaced() { return unplaced; }
    public int getMismatches() { return mismatches; }
    public int getReceived() { return received; }
    public int getRenewed() { return renewed; }
    public int getTerminated() { return terminated; }
    public Map<String, Integer> getEventCounts() { return eventCounts; }
}
