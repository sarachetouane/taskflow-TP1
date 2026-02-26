package ma.dentalTech.entities.dossierMedical;

import ma.dentalTech.entities.base.BaseEntity;
import java.time.LocalDate;

public class Ordonnance extends BaseEntity {
    private LocalDate date;
    private Consultation consultation; // Relation avec Consultation
    private DossierMedical dossierMedical; // Relation avec DossierMedical



    public Ordonnance() {}

    public Ordonnance(LocalDate date, Consultation consultation, DossierMedical dossierMedical) {
        this.date = date;
        this.consultation = consultation;
        this.dossierMedical = dossierMedical;
    }

    // Getters et Setters
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Consultation getConsultation() { return consultation; }
    public void setConsultation(Consultation consultation) { this.consultation = consultation; }

    public DossierMedical getDossierMedical() { return dossierMedical; }
    public void setDossierMedical(DossierMedical dossierMedical) { this.dossierMedical = dossierMedical; }
}