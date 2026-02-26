package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.mvc.controllers.ConsultationController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ConsultationPanel extends JPanel {

    private final ConsultationController controller = new ConsultationController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtDate;
    private JTextField txtStatut;
    private JTextField txtObservation;
    private JTextField txtDossierMedicalId;

    public ConsultationPanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerConsultations();
    }

    private void initUI() {

        // 🔹 Table
        model = new DefaultTableModel(
                new Object[]{"ID", "Date", "Statut", "Observation", "Dossier Médical"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔹 Formulaire
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));

        txtDate = new JTextField();
        txtStatut = new JTextField();
        txtObservation = new JTextField();
        txtDossierMedicalId = new JTextField();

        form.add(new JLabel("Date (YYYY-MM-DD):"));
        form.add(txtDate);

        form.add(new JLabel("Statut:"));
        form.add(txtStatut);

        form.add(new JLabel("Observation:"));
        form.add(txtObservation);

        form.add(new JLabel("Dossier Médical ID:"));
        form.add(txtDossierMedicalId);

        // 🔹 Boutons
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouterConsultation());
        btnSupprimer.addActionListener(e -> supprimerConsultation());

        form.add(btnAjouter);
        form.add(btnSupprimer);

        add(form, BorderLayout.SOUTH);
    }

    private void chargerConsultations() {
        model.setRowCount(0);
        List<Consultation> consultations = controller.getAllConsultations();
        for (Consultation c : consultations) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getDate(),
                    c.getStatut(),
                    c.getObservationMedecin(),
                    c.getDossierMedicalId()
            });
        }
    }

    private void ajouterConsultation() {
        try {
            Consultation consultation = new Consultation();
            consultation.setDate(LocalDate.parse(txtDate.getText()));
            consultation.setStatut(txtStatut.getText());
            consultation.setObservationMedecin(txtObservation.getText());
            consultation.setDossierMedicalId(Long.parseLong(txtDossierMedicalId.getText()));

            controller.ajouterConsultation(consultation);
            chargerConsultations();
            clearFields();

            JOptionPane.showMessageDialog(this, "Consultation ajoutée ✅");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void supprimerConsultation() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une consultation");
            return;
        }

        Long id = (Long) model.getValueAt(row, 0);
        controller.supprimerConsultation(id);
        chargerConsultations();
    }

    private void clearFields() {
        txtDate.setText("");
        txtStatut.setText("");
        txtObservation.setText("");
        txtDossierMedicalId.setText("");
    }
}
