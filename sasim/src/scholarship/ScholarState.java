package scholarship;

import application.CommitteeDecision;

import java.time.LocalDate;

/**
 * STATE pattern. Each situation a scholar can be in is a class implementing this contract.
 * Default methods do nothing, so a state only overrides the events it cares about
 * (e.g. Terminated ignores everything). No pile of ifs on a status field.
 */
public interface ScholarState {
    default void onReferral(StudentAssistant sa) { }
    default void onAssigned(StudentAssistant sa) { }
    default void onDutyDay(StudentAssistant sa, LocalDate date) { }
    default void onMonthEnd(StudentAssistant sa, LocalDate date) { }
    default void onSemesterEnd(StudentAssistant sa) { }
    default void onCommitteeDecision(StudentAssistant sa, CommitteeDecision d) { }

    /** Only the Active state takes DTR entries. */
    default boolean acceptsDtrEntries() { return false; }

    String getName();
}
