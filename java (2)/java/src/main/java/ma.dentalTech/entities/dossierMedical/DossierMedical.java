package ma.dentalTech.entities.dossierMedical;
import java.time.LocalDate;

import ma.dentalTech.entities.base.BaseEntity;

public class DossierMedical extends BaseEntity {

    private Long idDM;
    private LocalDate dateCreation;
    private Long patientId;

    public DossierMedical() {}

    public DossierMedical(Long idDM, LocalDate dateCreation, Long patientId) {
        this.idDM = idDM;
        this.dateCreation = dateCreation;
        this.patientId = patientId;
    }

    public Long getIdDM() { return idDM; }
    public void setIdDM(Long idDM) { this.idDM = idDM; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
}
