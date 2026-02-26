package ma.entities.classes;

import java.time.LocalDate;

public class Consultation {
    private long idConsultation;
    private LocalDate dateConsultation;
    private String statut;
    private String observationMedecin;
    private long idDM;

    public Consultation() {}

    public Consultation(long idConsultation, LocalDate dateConsultation, String statut, String observationMedecin, long idDM) {
        this.idConsultation = idConsultation;
        this.dateConsultation = dateConsultation;
        this.statut = statut;
        this.observationMedecin = observationMedecin;
        this.idDM = idDM;
    }

    public long getIdConsultation() { return idConsultation; }
    public void setIdConsultation(long idConsultation) { this.idConsultation = idConsultation; }
    public LocalDate getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDate dateConsultation) { this.dateConsultation = dateConsultation; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public String getObservationMedecin() { return observationMedecin; }
    public void setObservationMedecin(String observationMedecin) { this.observationMedecin = observationMedecin; }
    public long getIdDM() { return idDM; }
    public void setIdDM(long idDM) { this.idDM = idDM; }
}
