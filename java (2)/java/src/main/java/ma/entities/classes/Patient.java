package ma.entities.classes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import ma.entities.enums.Sexe;
import ma.entities.enums.Assurance;

public class Patient {

    private Long idPatient;
    private String nom;
    private LocalDate dateDeNaissance;
    private Sexe sexe;
    private String adresse;
    private String telephone;
    private Assurance assurance;

    public Patient(Long idPatient, String nom, LocalDate dateDeNaissance, Sexe sexe, String adresse, String telephone, Assurance assurance) {
        this.idPatient = idPatient;
        this.nom = nom;
        this.dateDeNaissance = dateDeNaissance;
        this.sexe = sexe;
        this.adresse = adresse;
        this.telephone = telephone;
        this.assurance = assurance;
    }

    public Patient() {
    }

    public Long getIdPatient() {
        return idPatient;
    }

    public String getNom() {
        return nom;
    }

    public LocalDate getDateDeNaissance() {
        return dateDeNaissance;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setIdPatient(Long idPatient) {
        this.idPatient = idPatient;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDateDeNaissance(LocalDate dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "idPatient=" + idPatient +
                ", nom='" + nom + '\'' +
                ", dateDeNaissance=" + dateDeNaissance +
                ", sexe=" + sexe +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                ", assurance=" + assurance +
                '}';
    }
}