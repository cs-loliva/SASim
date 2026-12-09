package patterns;

import organisation.Office;
import scholarship.StudentAssistant;

import java.util.List;

/** STRATEGY: picks an office for a scholar. Returns null if nothing fits (scholar keeps waiting). */
public interface AssignmentStrategy {
    Office match(StudentAssistant sa, List<Office> offices);
}
