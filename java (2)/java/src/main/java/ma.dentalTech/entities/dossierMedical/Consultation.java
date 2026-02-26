package ma.dentalTech.entities.dossierMedical;

import java.time.LocalDate;
import ma.dentalTech.entities.base.BaseEntity;

public class Consultation extends BaseEntity {

    private Long idConsultation;
    private LocalDate date;
    private String statut;
    private String observationMedecin;
    private Long dossierMedicalId;
    private String motif;




    public Consultation(Long idConsultation, LocalDate date,
                        String statut, String observationMedecin,
                        Long dossierMedicalId) {
        this.idConsultation = idConsultation;
        this.date = date;
        this.statut = statut;
        this.observationMedecin = observationMedecin;
        this.dossierMedicalId = dossierMedicalId;
    }

    public Consultation() {

    }

    public Long getIdConsultation() { return idConsultation; }
    public void setIdConsultation(Long idConsultation) { this.idConsultation = idConsultation; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getObservationMedecin() { return observationMedecin; }
    public void setObservationMedecin(String observationMedecin) { this.observationMedecin = observationMedecin; }

    public Long getDossierMedicalId() { return dossierMedicalId; }
    public void setDossierMedicalId(Long dossierMedicalId) { this.dossierMedicalId = dossierMedicalId; }

    // Méthodes pour le panel Swing
    public LocalDate getDateConsultation() {
        return date;
    }

    public String getMotif() {
        return statut != null ? statut : observationMedecin;
    }

    public void setMotif(String motif) {
        this.statut = motif;
    }

    public void setDescription(String description) {
        this.observationMedecin = description;
    }

}
