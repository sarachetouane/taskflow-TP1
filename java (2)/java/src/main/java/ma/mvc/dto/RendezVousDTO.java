package ma.mvc.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class RendezVousDTO {

    private Long idRDV;
    private LocalDate dateRdv;
    private LocalTime heure;
    private String motif;
    private String noteMedecin;
    private String statut;

    private Long idPatient;
    private Long idMedecin;

    public RendezVousDTO() {
    }

    public RendezVousDTO(Long idRDV, LocalDate dateRdv, LocalTime heure,
                         String motif, String noteMedecin, String statut,
                         Long idMedecin, Long idPatient) {
        this.idRDV = idRDV;
        this.dateRdv = dateRdv;
        this.heure = heure;
        this.motif = motif;
        this.noteMedecin = noteMedecin;
        this.statut = statut;
        this.idMedecin = idMedecin;
        this.idPatient = idPatient;
    }

    /* ========== GETTERS & SETTERS ========== */

    public Long getIdRDV() {
        return idRDV;
    }

    public void setIdRDV(Long idRDV) {
        this.idRDV = idRDV;
    }

    public LocalDate getDateRdv() {
        return dateRdv;
    }

    public void setDateRdv(LocalDate dateRdv) {
        this.dateRdv = dateRdv;
    }

    public LocalTime getHeure() {
        return heure;
    }

    public void setHeure(LocalTime heure) {
        this.heure = heure;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getNoteMedecin() {
        return noteMedecin;
    }

    public void setNoteMedecin(String noteMedecin) {
        this.noteMedecin = noteMedecin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(Long idPatient) {
        this.idPatient = idPatient;
    }

    public Long getIdMedecin() {
        return idMedecin;
    }

    public void setIdMedecin(Long idMedecin) {
        this.idMedecin = idMedecin;
    }
}
