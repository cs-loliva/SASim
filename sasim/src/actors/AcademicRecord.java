package actors;

//import here simconfig later from core

public class AcademicRecord {
    private double qpi;
    private boolean hasFailing;
    private boolean hasAF;
    private boolean nasINC;
    
    public AcademicRecord(double qpi, boolean hasFailing, boolean hasAF, boolean nasINC) {
        this.qpi = qpi;
        this.hasFailing = hasFailing;
        this.hasAF = hasAF;
        this.nasINC = nasINC;
    }

    public boolean meetsStanding() {
        return true;
    }
    public double getQPI() {
        return qpi;
    }
    public boolean hasFailing() {
        return hasFailing;
    }
    public boolean hasAF() {
        return hasAF;
    }
    public boolean hasINC() {
        return nasINC;
    }
}
