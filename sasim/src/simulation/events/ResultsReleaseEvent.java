package simulation.events;

import application.Application;
import application.ApplicationStatus;
import application.CommitteeDecision;
import organisation.CAAO;
import organisation.ScholarshipProgram;
import scholarship.ReferralLetter;
import scholarship.StudentAssistant;
import simulation.SimEvent;
import simulation.SimulationEngine;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Results out: scholars awarded, waitlist fills any open slots, referral letters issued, placement attempted. */
public class ResultsReleaseEvent extends SimEvent {
    public ResultsReleaseEvent(LocalDate date) { super(date); }

    @Override
    public void execute(SimulationEngine eng) {
        CAAO caao = eng.getUniversity().getCaao();
        ScholarshipProgram program = caao.getProgram();
        List<StudentAssistant> newScholars = new ArrayList<>();

        for (Application a : caao.applicationsWithStatus(ApplicationStatus.APPROVED)) {
            newScholars.add(program.award(a));
        }
        // Waitlist: promote while there is a free slot.
        while (program.hasSlot() && !program.getWaitlist().isEmpty()) {
            Application promoted = program.getWaitlist().promote();
            promoted.transitionTo(ApplicationStatus.APPROVED);
            promoted.setDecision(new CommitteeDecision(date, ApplicationStatus.APPROVED, "Promoted from waitlist"));
            program.reserve();
            newScholars.add(program.award(promoted));
        }

        LocalDate start = eng.getCalendar().getSemesterStart();
        int retryDays = eng.getConfig().getMismatchRetryDays();
        for (StudentAssistant sa : newScholars) {
            ReferralLetter letter = caao.issueReferral(sa, date);
            caao.placeScholar(sa, letter, eng.getUniversity().getOffices(), start, retryDays);
        }
    }
}
