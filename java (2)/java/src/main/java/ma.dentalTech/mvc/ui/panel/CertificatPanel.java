package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.Certificat;
import ma.dentalTech.mvc.controllers.CertificatController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class CertificatPanel extends JPanel {

    private final CertificatController controller = new CertificatController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtDateDebut;
    private JTextField txtDateFin;
    private JTextField txtDuree;
    private JTextField txtNote;
    private JTextField txtDossierId;
    private JTextField txtConsultationId;
    private JTextField txtDescription;

    public CertificatPanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerCertificats();
    }

    private void initUI() {

        // ===== TABLE =====
        model = new DefaultTableModel(
                new Object[]{"ID", "Début", "Fin", "Durée", "Dossier", "Consultation", "Description"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== FORMULAIRE =====
        // ===== FORMULAIRE =====
        JPanel form = new JPanel(new GridLayout(4, 4, 8, 8));

        txtDateDebut = new JTextField("2025-01-01");
        txtDateFin = new JTextField("2025-01-02");
        txtDuree = new JTextField();
        txtNote = new JTextField();
        txtDossierId = new JTextField();
        txtConsultationId = new JTextField();
        txtDescription = new JTextField();

        form.add(new JLabel("Date début (YYYY-MM-DD)"));
        form.add(txtDateDebut);
        form.add(new JLabel("Date fin (YYYY-MM-DD)"));
        form.add(txtDateFin);

        form.add(new JLabel("Durée"));
        form.add(txtDuree);
        form.add(new JLabel("Note médecin"));
        form.add(txtNote);

        form.add(new JLabel("Dossier médical ID"));
        form.add(txtDossierId);
        form.add(new JLabel("Consultation ID"));
        form.add(txtConsultationId);

        form.add(new JLabel("Description"));
        form.add(txtDescription);

// ===== PANEL DES BOUTONS =====
        JPanel buttonsPanel = new JPanel(new FlowLayout());
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        buttonsPanel.add(btnAjouter);
        buttonsPanel.add(btnModifier);
        buttonsPanel.add(btnSupprimer);

// Ajouter form + buttonsPanel au panel principal
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(form, BorderLayout.CENTER);
        southPanel.add(buttonsPanel, BorderLayout.SOUTH);

        add(southPanel, BorderLayout.SOUTH);


        // ===== EVENTS =====
        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());

        table.getSelectionModel().addListSelectionListener(e -> remplirFormulaire());
    }

    private void chargerCertificats() {
        model.setRowCount(0);
        List<Certificat> certificats = controller.getAllCertificats();
        for (Certificat c : certificats) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getDateDebut(),
                    c.getDateFin(),
                    c.getDuree(),
                    c.getDossierMedicalId(),
                    c.getConsultationId(),
                    c.getDescription()
            });
        }
    }

    private void ajouter() {
        try {
            controller.ajouterCertificat(
                    LocalDate.parse(txtDateDebut.getText()),
                    LocalDate.parse(txtDateFin.getText()),
                    Integer.parseInt(txtDuree.getText()),
                    txtNote.getText(),
                    Long.parseLong(txtDossierId.getText()),
                    Long.parseLong(txtConsultationId.getText()),
                    txtDescription.getText()
            );
            chargerCertificats();
            viderForm();
        } catch (Exception ex) {
            afficherErreur(ex.getMessage());
        }
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row == -1) {
            afficherErreur("Sélectionnez un certificat");
            return;
        }

        try {
            Long id = (Long) model.getValueAt(row, 0);

            controller.modifierCertificat(
                    id,
                    LocalDate.parse(txtDateDebut.getText()),
                    LocalDate.parse(txtDateFin.getText()),
                    Integer.parseInt(txtDuree.getText()),
                    txtNote.getText(),
                    Long.parseLong(txtDossierId.getText()),
                    Long.parseLong(txtConsultationId.getText()),
                    txtDescription.getText()
            );
            chargerCertificats();
        } catch (Exception ex) {
            afficherErreur(ex.getMessage());
        }
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row == -1) {
            afficherErreur("Sélectionnez un certificat à supprimer");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Voulez-vous vraiment supprimer ce certificat ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            Long id = (Long) model.getValueAt(row, 0);
            controller.supprimerCertificat(id);
            chargerCertificats();
            viderForm();
        }
    }

    private void remplirFormulaire() {
        int row = table.getSelectedRow();
        if (row != -1) {
            txtDateDebut.setText(model.getValueAt(row, 1).toString());
            txtDateFin.setText(model.getValueAt(row, 2).toString());
            txtDuree.setText(model.getValueAt(row, 3).toString());
            txtDossierId.setText(model.getValueAt(row, 4).toString());
            txtConsultationId.setText(model.getValueAt(row, 5).toString());
            txtDescription.setText(model.getValueAt(row, 6).toString());
        }
    }

    private void viderForm() {
        txtDateDebut.setText("");
        txtDateFin.setText("");
        txtDuree.setText("");
        txtNote.setText("");
        txtDossierId.setText("");
        txtConsultationId.setText("");
        txtDescription.setText("");
    }

    private void afficherErreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
