package actors;

import simulation.SimulationConfig;

/** A student's grades. One per Student. Owns CAAO's academic-standing rule. */
public class AcademicRecord {
    private final double qpi;
    private final boolean hasFailing;
    private final boolean hasAF;
    private final boolean hasINC;

    public AcademicRecord(double qpi, boolean hasFailing, boolean hasAF, boolean hasINC) {
        this.qpi = qpi;
        this.hasFailing = hasFailing;
        this.hasAF = hasAF;
        this.hasINC = hasINC;
    }

    /** CAAO's rule: QPI at least 2.5 AND no failing grade, AF or INC. */
    public boolean meetsStanding() {
        return qpi >= SimulationConfig.MIN_QPI && !hasFailing && !hasAF && !hasINC;
    }

    public double getQpi() { return qpi; }
    public boolean hasFailing() { return hasFailing; }
    public boolean hasAF() { return hasAF; }
    public boolean hasINC() { return hasINC; }
}
