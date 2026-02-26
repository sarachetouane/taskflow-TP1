package ma.dentalTech.mvc.dto;


import java.time.LocalDate;

public class DossierMedicalDTO {

    private Long id;
    private LocalDate dateCreation;
    private Long patientId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }
}
