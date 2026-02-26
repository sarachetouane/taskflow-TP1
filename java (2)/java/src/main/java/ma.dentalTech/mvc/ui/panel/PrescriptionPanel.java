package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.*;
import ma.dentalTech.mvc.controllers.PrescriptionController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PrescriptionPanel extends JPanel {

    private final PrescriptionController controller = new PrescriptionController();
    private final DefaultTableModel model;

    private JTextField txtQuantite;
    private JTextField txtFrequence;
    private JTextField txtDuree;
    private JTextField txtOrdonnanceId;
    private JTextField txtMedicamentId;

    private JTable table;

    public PrescriptionPanel() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"ID", "Quantité", "Fréquence", "Durée", "Ordonnance", "Médicament"}, 0
        );
        table = new JTable(model);

        add(createFormPanel(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        loadData();
    }

    /* ================= FORM ================= */

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

        txtQuantite = new JTextField();
        txtFrequence = new JTextField();
        txtDuree = new JTextField();
        txtOrdonnanceId = new JTextField();
        txtMedicamentId = new JTextField();

        panel.add(new JLabel("Quantité"));
        panel.add(txtQuantite);

        panel.add(new JLabel("Fréquence"));
        panel.add(txtFrequence);

        panel.add(new JLabel("Durée (jours)"));
        panel.add(txtDuree);

        panel.add(new JLabel("Ordonnance ID"));
        panel.add(txtOrdonnanceId);

        panel.add(new JLabel("Médicament ID"));
        panel.add(txtMedicamentId);

        return panel;
    }

    /* ================= BUTTONS ================= */

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());

        panel.add(btnAjouter);
        panel.add(btnModifier);
        panel.add(btnSupprimer);

        return panel;
    }

    /* ================= ACTIONS ================= */

    private void ajouter() {
        Prescription p = buildPrescription(null);
        controller.ajouter(p);
        loadData();
        clearFields();
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);
        Prescription p = buildPrescription(id);
        controller.modifier(p);
        loadData();
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);
        controller.supprimer(id);
        loadData();
    }

    /* ================= UTILS ================= */

    private Prescription buildPrescription(Long id) {
        Prescription p = new Prescription();
        p.setId(id);
        p.setQuantite(Integer.parseInt(txtQuantite.getText()));
        p.setFrequence(txtFrequence.getText());
        p.setDureeEnJours(Integer.parseInt(txtDuree.getText()));

        Ordonnance ord = new Ordonnance();
        ord.setId(Long.parseLong(txtOrdonnanceId.getText()));
        p.setOrdonnance(ord);

        Medicament med = new Medicament();
        med.setId(Long.parseLong(txtMedicamentId.getText()));
        p.setMedicament(med);

        return p;
    }

    private void loadData() {
        model.setRowCount(0);
        for (Prescription p : controller.getAll()) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getQuantite(),
                    p.getFrequence(),
                    p.getDureeEnJours(),
                    p.getOrdonnance() != null ? p.getOrdonnance().getId() : null,
                    p.getMedicament() != null ? p.getMedicament().getId() : null
            });
        }
    }

    private void clearFields() {
        txtQuantite.setText("");
        txtFrequence.setText("");
        txtDuree.setText("");
        txtOrdonnanceId.setText("");
        txtMedicamentId.setText("");
    }
}
