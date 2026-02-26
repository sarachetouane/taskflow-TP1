package ma.cabinetDentaire.mvc.controllers;

import ma.cabinetDentaire.entities.Utilisateur;
import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.service.modules.AuthService;
import ma.cabinetDentaire.service.modules.RoleService;
import ma.cabinetDentaire.mvc.ui.admin.AdminUI;
import ma.cabinetDentaire.mvc.ui.MedecinUI;
import ma.cabinetDentaire.mvc.ui.SecretaireUI;

import javax.swing.*;
import java.util.List;

public class AuthController {

    // =========================
    // SERVICES (EXISTANTS)
    // =========================
    private final AuthService authService = new AuthService();
    private final RoleService roleService = new RoleService();

    // ======================================================
    // MÉTHODE EXISTANTE (NE PAS SUPPRIMER)
    // ======================================================
    public void login(String email, String motDePasse) {

        Utilisateur user = authService.authenticate(email, motDePasse);

        if (user == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Email ou mot de passe incorrect",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Libelle role = authService.getUserRole(user.getIdUser());
        Long roleId = roleService.getRoleIdByUserId(user.getIdUser());

        List<String> privileges =
                roleService.getPrivilegesByRoleId(roleId);

        String nomUser = user.getNom();     // ✅ AJOUT
        String roleName = role.name();      // ✅ AJOUT

        JOptionPane.showMessageDialog(
                null,
                "Bienvenue " + nomUser + " (" + role + ")"
        );

        switch (role) {
            case ADMIN ->
                    new AdminUI(privileges, nomUser, roleName).setVisible(true);

            case MEDECIN ->
                    new MedecinUI(privileges, nomUser, roleName).setVisible(true);

            case SECRETAIRE ->
                    new SecretaireUI(privileges, nomUser, roleName).setVisible(true);
        }
    }

    // ======================================================
    // 🔹 MÉTHODES AJOUTÉES POUR LoginUI (INCHANGÉES)
    // ======================================================

    public Utilisateur authenticate(String email, String motDePasse) {
        return authService.authenticate(email, motDePasse);
    }

    public Libelle getUserRole(Long userId) {
        return authService.getUserRole(userId);
    }

    public List<String> getPrivilegesByUserId(Long userId) {
        return roleService.getPrivilegesByUserId(userId);
    }
}
