package ma.cabinetDentaire.service.modules;

import ma.cabinetDentaire.entities.Utilisateur;
import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.repository.modules.Role.RoleRepository;
import ma.cabinetDentaire.repository.modules.Role.RoleRepositoryImpl;
import ma.cabinetDentaire.repository.modules.Utilisateur.UtilisateurRepository;
import ma.cabinetDentaire.repository.modules.Utilisateur.UtilisateurRepositoryImpl;

public class AuthService {


        private final UtilisateurRepository userRepo = new UtilisateurRepositoryImpl();
        private final RoleRepository roleRepo = new RoleRepositoryImpl();


        public Utilisateur authenticate(String email, String motDePasse) {
            return userRepo.findByEmailAndPassword(email, motDePasse);
        }


        public Libelle getUserRole(Long userId) {
            return roleRepo.findRoleByUserId(userId);
        }
    }

