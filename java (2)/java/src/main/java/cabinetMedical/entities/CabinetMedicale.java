package cabinetMedical.entities;

import java.time.LocalTime;

public class CabinetMedicale {
    
    private Long idCabinet;
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    private LocalTime heureOuverture;
    private LocalTime heureFermeture;
    private Integer capacitePatients;
    private String specialite;
    private Boolean actif;

    public CabinetMedicale() {}

    public CabinetMedicale(Long idCabinet, String nom, String adresse, String telephone, 
                         String email, LocalTime heureOuverture, LocalTime heureFermeture,
                         Integer capacitePatients, String specialite, Boolean actif) {
        this.idCabinet = idCabinet;
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        this.heureOuverture = heureOuverture;
        this.heureFermeture = heureFermeture;
        this.capacitePatients = capacitePatients;
        this.specialite = specialite;
        this.actif = actif;
    }

    // Getters and Setters
    public Long getIdCabinet() {
        return idCabinet;
    }

    public void setIdCabinet(Long idCabinet) {
        this.idCabinet = idCabinet;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalTime getHeureOuverture() {
        return heureOuverture;
    }

    public void setHeureOuverture(LocalTime heureOuverture) {
        this.heureOuverture = heureOuverture;
    }

    public LocalTime getHeureFermeture() {
        return heureFermeture;
    }

    public void setHeureFermeture(LocalTime heureFermeture) {
        this.heureFermeture = heureFermeture;
    }

    public Integer getCapacitePatients() {
        return capacitePatients;
    }

    public void setCapacitePatients(Integer capacitePatients) {
        this.capacitePatients = capacitePatients;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }

    @Override
    public String toString() {
        return "CabinetMedicale{" +
                "idCabinet=" + idCabinet +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", heureOuverture=" + heureOuverture +
                ", heureFermeture=" + heureFermeture +
                ", capacitePatients=" + capacitePatients +
                ", specialite='" + specialite + '\'' +
                ", actif=" + actif +
                '}';
    }
}
