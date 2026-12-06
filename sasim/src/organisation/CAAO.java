package organisation;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class CAAO {
    private final ScholarshipProgram program;
    private final AssignmentStrategy assignmentStrategy;
    private final List<CAAOStaff> staff;

    public void openApplications() {
        received.clear();
    }
    public void receiveApplication(Application a) {
        received.add(a);
    }
    
}
