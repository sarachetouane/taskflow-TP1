package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.Sexe;
import java.time.LocalDate;

public class Medecin extends Staff {

    private String specialite;

    public Medecin() {
        super();
    }

    // 🔹 Constructeur COMPLET (utilisé par mapMedecin)
    public Medecin(
            Long idUser,
            String nom,
            String email,
            String adresse,
            String cin,
            String tel,
            Sexe sexe,
            String login,
            String motDePass,
            LocalDate lastLoginDate,
            LocalDate dateNaissance,
            Double salaire,
            Double prime,
            LocalDate dateRecrutement,
            Integer soldeConge,
            String specialite
    ) {
        super(
                idUser,
                nom,
                email,
                adresse,
                cin,
                tel,
                sexe,
                login,
                motDePass,
                lastLoginDate,
                dateNaissance,
                salaire,
                prime,
                dateRecrutement,
                soldeConge
        );
        this.specialite = specialite;
    }

    // 🔹 Constructeur simple
    public Medecin(Double salaire, Double prime, LocalDate dateRecrutement,
                   Integer soldeConge, String specialite) {
        super(salaire, prime, dateRecrutement, soldeConge);
        this.specialite = specialite;
    }

    // ================= GETTERS / SETTERS =================

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    @Override
    public String toString() {
        return """
            Medecin {
                id = %d,
                nom = '%s',
                email = '%s'
            }
            """.formatted(getIdUser(), getNom(), getEmail());
    }
}
