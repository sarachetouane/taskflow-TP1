package ma.cabinetDentaire;

import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.mvc.controllers.AdminController;
import ma.cabinetDentaire.mvc.ui.LoginUI;
import ma.cabinetDentaire.mvc.ui.admin.AdminUI;
import ma.cabinetDentaire.mvc.ui.MedecinUI;
import ma.cabinetDentaire.mvc.ui.SecretaireUI;
import ma.cabinetDentaire.repository.modules.Admin.AdminRepositoryImpl;
import ma.cabinetDentaire.service.modules.AdminService;

import javax.swing.*;
import java.util.List;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            LoginUI loginUI = new LoginUI(App::onLoginSuccess);
            loginUI.setVisible(true);
        });
    }

    // 🔐 Callback après login
    public static void onLoginSuccess(Libelle role, List<String> privileges) {

        // 👉 temporaire (plus tard : vrai user depuis DB)
        String nomUser = "Utilisateur connecté";

        switch (role) {

            case ADMIN -> launchAdmin(privileges, nomUser, role.name());

            case MEDECIN -> launchMedecin(privileges, nomUser, role.name());

            case SECRETAIRE -> launchSecretaire(privileges, nomUser, role.name());

            default -> {
                JOptionPane.showMessageDialog(
                        null,
                        "Accès refusé : rôle non reconnu"
                );
                System.exit(0);
            }
        }
    }

    /* ================= ADMIN ================= */

    private static void launchAdmin(
        List<String> privileges,
        String nomUser,
        String role
                ){
        AdminUI adminUI =
                new AdminUI(privileges, nomUser, role);

        adminUI.setVisible(true);
    }


    /* ================= MEDECIN ================= */

    private static void launchMedecin(
            List<String> privileges,
            String nomUser,
            String role
    ) {

        MedecinUI medecinUI =
                new MedecinUI(privileges, nomUser, role);

        medecinUI.setVisible(true);
    }

    /* ================= SECRETAIRE ================= */

    private static void launchSecretaire(
            List<String> privileges,
            String nomUser,
            String role
    ) {

        SecretaireUI secretaireUI =
                new SecretaireUI(privileges, nomUser, role);

        secretaireUI.setVisible(true);
    }
}
