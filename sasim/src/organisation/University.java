package organisation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ROOT object, where the simulation starts. Owns CAAO, ITO and the committee (they only exist inside
 * the university); HOLDS the offices (offices exist for their own work, not just for the scholarship).
 */
public class University {
    private final String name = "ADNU";
    private final CAAO caao;
    private final InstitutionalTestingOffice ito;
    private final ScholarshipCommittee committee;
    private final List<Office> offices = new ArrayList<>();

    public University(CAAO caao, InstitutionalTestingOffice ito, ScholarshipCommittee committee, List<Office> offices) {
        this.caao = caao;
        this.ito = ito;
        this.committee = committee;
        this.offices.addAll(offices);
    }

    public String getName() { return name; }
    public CAAO getCaao() { return caao; }
    public InstitutionalTestingOffice getIto() { return ito; }
    public ScholarshipCommittee getCommittee() { return committee; }
    public List<Office> getOffices() { return Collections.unmodifiableList(offices); }
}
