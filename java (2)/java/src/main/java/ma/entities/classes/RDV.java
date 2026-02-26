package ma.entities.classes;
import java.time.LocalDate;
import java.time.LocalTime;

public class RDV {

    private Long idRDV;

    private LocalDate dateRdv;
    private LocalTime heure;
    private String motif;
    private String noteMedecin;
    private String statut;
    private Patient patient;
    private Medecin medecin;

    public RDV() {

    }

    public Long getIdRDV() {
        return idRDV;
    }

    public RDV(LocalDate dateRdv, LocalTime heure, String noteMedecin, String motif, String statut, Medecin medecin, Patient patient) {
        this.dateRdv = dateRdv;
        this.heure = heure;
        this.noteMedecin = noteMedecin;
        this.motif = motif;
        this.statut = statut;
        this.medecin = medecin;
        this.patient = patient;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNoteMedecin() {
        return noteMedecin;
    }

    public void setNoteMedecin(String noteMedecin) {
        this.noteMedecin = noteMedecin;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }


}
