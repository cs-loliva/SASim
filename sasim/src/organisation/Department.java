package organisation;

import actors.OfficeHead;

import java.time.LocalTime;
import java.util.Set;

/** The actual host in the simulation. Office stays the general idea that Assignment and matching work with. */
public class Department extends Office {
    public Department(String name, int availableSlots, Set<String> requiredSkills,
                      OfficeHead head, LocalTime openFrom) {
        super(name, availableSlots, requiredSkills, head, openFrom);
        linkHead();
    }
}
