package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.Sexe;

import java.time.LocalDate;

public class Secretaire extends Staff {

    private String numCNSS;
    private double commission;

    public Secretaire(Long idUser, String nom, String email, String adresse, String cin, String tel, Sexe sexe, String login, String motDePass, LocalDate lastLoginDate, LocalDate dateNaissance, Double salaire, Double prime, LocalDate dateRecrutement, Integer soldeConge, String numCNSS, double commission) {
        super(idUser, nom, email, adresse, cin, tel, sexe, login, motDePass, lastLoginDate, dateNaissance, salaire, prime, dateRecrutement, soldeConge);
        this.numCNSS = numCNSS;
        this.commission = commission;
    }
    public Secretaire(){
        super();
    }

    public String getNumCNSS() {
        return numCNSS;
    }

    public void setNumCNSS(String numCNSS) {
        this.numCNSS = numCNSS;
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    @Override
    public String toString() {
        return """
            Secretaire {
                id = %d,
                nom = '%s',
                email = '%s'
            }
            """.formatted(getIdUser(), getNom(), getEmail());
    }
}
