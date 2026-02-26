package ma.cabinetDentaire.repository.modules.Utilisateur;

import ma.cabinetDentaire.entities.Utilisateur;

import java.time.LocalDate;
import java.util.List;

public interface UtilisateurRepository {

    Utilisateur findByEmailAndPassword(String email, String motDePasse);

}
