package ma.cabinetDentaire.service.modules;

import ma.cabinetDentaire.entities.Utilisateur;
import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.repository.modules.Role.RoleRepository;
import ma.cabinetDentaire.repository.modules.Role.RoleRepositoryImpl;
import ma.cabinetDentaire.repository.modules.Utilisateur.UtilisateurRepository;
import ma.cabinetDentaire.repository.modules.Utilisateur.UtilisateurRepositoryImpl;

import java.time.LocalDate;
import java.util.List;

public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final RoleRepository roleRepository;

    public UtilisateurService() {
        this.utilisateurRepository = new UtilisateurRepositoryImpl();
        this.roleRepository = new RoleRepositoryImpl();
    }

    public Libelle getRoleByUserId(Long idUser) {

        if (idUser == null || idUser <= 0) {
            throw new IllegalArgumentException("ID utilisateur invalide");
        }

        return roleRepository.findRoleByUserId(idUser);
    }

    public Utilisateur login(String email, String motDePasse) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email obligatoire");
        }

        if (motDePasse == null || motDePasse.isBlank()) {
            throw new IllegalArgumentException("Mot de passe obligatoire");
        }

        Utilisateur u =
                utilisateurRepository.findByEmailAndPassword(email, motDePasse);

        if (u == null) {
            throw new IllegalArgumentException("Email ou mot de passe incorrect");
        }

        return u;
    }


}
