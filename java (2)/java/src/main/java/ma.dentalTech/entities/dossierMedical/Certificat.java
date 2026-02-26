package ma.dentalTech.entities.dossierMedical;

import ma.dentalTech.entities.base.BaseEntity;
import java.time.LocalDate;


public class Certificat extends BaseEntity {
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Integer duree;
    private String noteMedecin;
    private Long dossierMedicalId;  // ID seulement, pas l'objet complet
    private Long consultationId;
    private String description;
// ID seulement, pas l'objet complet

    // Constructeurs
    public Certificat() {
    }

    public Certificat(LocalDate dateDebut, LocalDate dateFin, Integer duree,
                      String noteMedecin, Long dossierMedicalId, Long consultationId) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.duree = duree;
        this.noteMedecin = noteMedecin;
        this.dossierMedicalId = dossierMedicalId;
        this.consultationId = consultationId;
    }

    // Getters et Setters
    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public Integer getDuree() {
        return duree;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public String getNoteMedecin() {
        return noteMedecin;
    }

    public void setNoteMedecin(String noteMedecin) {
        this.noteMedecin = noteMedecin;
    }

    public Long getDossierMedicalId() {
        return dossierMedicalId;
    }

    public void setDossierMedicalId(Long dossierMedicalId) {
        this.dossierMedicalId = dossierMedicalId;
    }

    public Long getConsultationId() {
        return consultationId;
    }

    public void setConsultationId(Long consultationId) {
        this.consultationId = consultationId;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}