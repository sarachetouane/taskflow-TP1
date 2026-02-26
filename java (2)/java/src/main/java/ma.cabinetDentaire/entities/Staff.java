package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.Sexe;

import java.time.LocalDate;

public class Staff extends Utilisateur{
    private Double salaire;
    private Double prime;
    private LocalDate dateRecrutement;
    private Integer soldeConge = 0;


    public Staff(Long idUser, String nom, String email, String adresse, String cin, String tel, Sexe sexe, String login, String motDePass, LocalDate lastLoginDate, LocalDate dateNaissance, Double salaire, Double prime, LocalDate dateRecrutement, Integer soldeCongé) {
        super(idUser, nom, email, adresse, cin, tel, sexe, login, motDePass, lastLoginDate, dateNaissance);
        this.salaire = salaire;
        this.prime = prime;
        this.dateRecrutement = dateRecrutement;
        this.soldeConge = (soldeCongé != null) ? soldeCongé : 0;

    }

    public Staff(Double salaire, Double prime, LocalDate dateRecrutement, Integer soldeCongé) {
        this.salaire = salaire;
        this.prime = prime;
        this.dateRecrutement = dateRecrutement;
        this.soldeConge = (soldeCongé != null) ? soldeCongé : 0;
    }
    public Staff() {
        super(); // appelle User()
    }


    public Double getSalaire() {
        return salaire;
    }

    public void setSalaire(Double salaire) {
        this.salaire = salaire;
    }

    public Double getPrime() {
        return prime;
    }

    public void setPrime(Double prime) {
        this.prime = prime;
    }

    public LocalDate getDateRecrutement() {
        return dateRecrutement;
    }

    public void setDateRecrutement(LocalDate dateRecrutement) {
        this.dateRecrutement = dateRecrutement;
    }

    public Integer getSoldeConge() {
        return soldeConge;
    }

    public void setSoldeConge(Integer soldeConge) {
        this.soldeConge = soldeConge;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "salaire=" + salaire +
                ", prime=" + prime +
                ", dateRecrutement=" + dateRecrutement +
                ", soldeConge=" + soldeConge +
                '}';
    }
}
