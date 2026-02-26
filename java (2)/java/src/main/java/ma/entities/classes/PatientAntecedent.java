package ma.entities.classes;

import java.time.LocalDate;

public class PatientAntecedent {

    private Long idPatient;
    private Long idAntecedent;
    private LocalDate dateAjout;

    public PatientAntecedent(Long idPatient, Long idAntecedent, LocalDate dateAjout) {
        this.idPatient = idPatient;
        this.idAntecedent = idAntecedent;
        this.dateAjout = dateAjout;
    }

    public Long getIdPatient() { return idPatient; }
    public Long getIdAntecedent() { return idAntecedent; }
    public LocalDate getDateAjout() { return dateAjout; }
}
