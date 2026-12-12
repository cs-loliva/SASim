package patterns;

import organisation.Office;
import scholarship.StudentAssistant;

import java.util.List;

/** Baseline: first office with an opening and matching skills, IGNORING schedules. Compare with ScheduleFit. */
public class FirstAvailableMatching implements AssignmentStrategy {
    @Override
    public Office match(StudentAssistant sa, List<Office> offices) {
        for (Office o : offices) {
            if (o.hasOpening() && o.acceptsProgram(sa.getStudent().getProgram())) return o;
        }
        return null;
    }
}
