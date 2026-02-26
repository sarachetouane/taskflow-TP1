package ma.cabinetDentaire.mvc.ui.components;

import ma.cabinetDentaire.entities.*;

import javax.swing.*;
import java.awt.*;

public class ProfileDialog extends JDialog {

    public ProfileDialog(Window parent, Utilisateur user, Role role) {

        super(parent, "Mon Profil", ModalityType.APPLICATION_MODAL);
        setSize(450, 420);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        addField(form, "Nom", user.getNom());
        addField(form, "Email", user.getEmail());
        addField(form, "Login", user.getLogin());
        addField(form, "Téléphone", user.getTel());
        addField(form, "Adresse", user.getAdresse());
        addField(form, "CIN", user.getCin());
        addField(form, "Sexe", user.getSexe() != null ? user.getSexe().name() : "");
        addField(form, "Date naissance",
                user.getDateNaissance() != null ? user.getDateNaissance().toString() : "");

        addField(form, "Rôle", role.getLibelle().name());

        // ===== INFOS STAFF =====
        if (user instanceof Staff staff) {
            addField(form, "Salaire", String.valueOf(staff.getSalaire()));
            addField(form, "Prime", String.valueOf(staff.getPrime()));
            addField(form, "Date recrutement",
                    staff.getDateRecrutement() != null ? staff.getDateRecrutement().toString() : "");
            addField(form, "Solde congé", String.valueOf(staff.getSoldeConge()));
        }

        // ===== INFOS MEDECIN =====
        if (user instanceof Medecin medecin) {
            addField(form, "Spécialité", medecin.getSpecialite());
        }

        // ===== INFOS SECRETAIRE =====
        if (user instanceof Secretaire sec) {
            addField(form, "CNSS", sec.getNumCNSS());
            addField(form, "Commission", String.valueOf(sec.getCommission()));
        }

        JButton close = new JButton("Fermer");
        close.addActionListener(e -> dispose());

        add(new JScrollPane(form), BorderLayout.CENTER);
        add(close, BorderLayout.SOUTH);
    }

    private void addField(JPanel panel, String label, String value) {
        panel.add(new JLabel(label + " :"));
        JTextField field = new JTextField(value);
        field.setEditable(false);
        panel.add(field);
    }
}
