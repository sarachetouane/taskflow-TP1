package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.mvc.controllers.DossierMedicalController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class DossierMedicalPanel extends JPanel {

    private final DossierMedicalController controller = new DossierMedicalController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtDateCreation;
    private JTextField txtPatientId;
    private JLabel lblTotal;

    public DossierMedicalPanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerDossiers();
    }

    private void initUI() {

        // 🔹 Table
        model = new DefaultTableModel(
                new Object[]{"ID", "Date de création", "Patient ID"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔹 Formulaire
        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));

        txtDateCreation = new JTextField();
        txtPatientId = new JTextField();

        form.add(new JLabel("Date création (YYYY-MM-DD):"));
        form.add(txtDateCreation);

        form.add(new JLabel("Patient ID:"));
        form.add(txtPatientId);

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouterDossier());
        btnSupprimer.addActionListener(e -> supprimerDossier());

        form.add(btnAjouter);
        form.add(btnSupprimer);

        add(form, BorderLayout.SOUTH);

        // 🔹 Header
        lblTotal = new JLabel();
        lblTotal.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTotal, BorderLayout.NORTH);
    }

    private void chargerDossiers() {
        model.setRowCount(0);
        List<DossierMedical> dossiers = controller.getAllDossiers();
        for (DossierMedical d : dossiers) {
            model.addRow(new Object[]{
                    d.getId(),
                    d.getDateCreation(),
                    d.getPatientId()
            });
        }
        lblTotal.setText("Total dossiers médicaux : " + controller.countDossiers());
    }

    private void ajouterDossier() {
        try {
            DossierMedical dossier = new DossierMedical();
            dossier.setDateCreation(LocalDate.parse(txtDateCreation.getText()));
            dossier.setPatientId(Long.parseLong(txtPatientId.getText()));

            controller.ajouterDossier(dossier);
            chargerDossiers();
            clearFields();

            JOptionPane.showMessageDialog(this, "Dossier médical ajouté ✅");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void supprimerDossier() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un dossier médical");
            return;
        }

        Long id = (Long) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Supprimer ce dossier médical ?\n⚠️ Toutes les consultations associées seront supprimées",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            controller.supprimerDossier(id);
            chargerDossiers();
        }
    }

    private void clearFields() {
        txtDateCreation.setText("");
        txtPatientId.setText("");
    }
}
