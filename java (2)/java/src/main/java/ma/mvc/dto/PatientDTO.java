package ma.mvc.dto;

import ma.entities.enums.Assurance;
import ma.entities.enums.Sexe;

public class PatientDTO {

    private Long id;
    private String nom;
    private String dateNaissance; // String pour l'UI
    private Sexe sexe;
    private String adresse;
    private String telephone;
    private Assurance assurance;

    public PatientDTO() {}

    public PatientDTO(Long id, String nom, String dateNaissance,
                      Sexe sexe, String adresse, String telephone, Assurance assurance) {
        this.id = id;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.adresse = adresse;
        this.telephone = telephone;
        this.assurance = assurance;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getDateNaissance() { return dateNaissance; }
    public Sexe getSexe() { return sexe; }
    public String getAdresse() { return adresse; }
    public String getTelephone() { return telephone; }
    public Assurance getAssurance() { return assurance; }

    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }
    public void setSexe(Sexe sexe) { this.sexe = sexe; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setAssurance(Assurance assurance) { this.assurance = assurance; }


}
