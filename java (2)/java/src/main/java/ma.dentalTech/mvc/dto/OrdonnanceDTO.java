package ma.dentalTech.mvc.dto;

import java.time.LocalDate;

public class OrdonnanceDTO {

    private Long id;
    private LocalDate date;
    private Long dossierMedicalId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getDossierMedicalId() { return dossierMedicalId; }
    public void setDossierMedicalId(Long dossierMedicalId) {
        this.dossierMedicalId = dossierMedicalId;
    }
}
