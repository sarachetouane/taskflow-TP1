package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.Sexe;

import java.time.LocalDate;

public class Admin extends Utilisateur{
    public Admin(Long idUser, String nom, String email, String adresse, String cin, String tel, Sexe sexe, String login, String motDePass, LocalDate lastLoginDate, LocalDate dateNaissance) {
        super(idUser, nom, email, adresse, cin, tel, sexe, login, motDePass, lastLoginDate, dateNaissance);
    }

    public Admin() {
    }


    @Override
    public String toString() {
        return """
            Admin {
                id = %d,
                nom = '%s',
                email = '%s'
            }
            """.formatted(getIdUser(), getNom(), getEmail());
    }
}
