package patterns;

import organisation.Office;
import scholarship.StudentAssistant;

import java.util.List;

/** The realistic default: first office with an opening, matching skills AND a schedule that fits classes. */
public class ScheduleFitMatching implements AssignmentStrategy {
    @Override
    public Office match(StudentAssistant sa, List<Office> offices) {
        for (Office o : offices) {
            if (o.hasOpening() && o.acceptsProgram(sa.getStudent().getProgram())
                    && o.getHead().requestSchedule().fits(sa.getStudent().availability())) {
                return o;
            }
        }
        return null;
    }
}
