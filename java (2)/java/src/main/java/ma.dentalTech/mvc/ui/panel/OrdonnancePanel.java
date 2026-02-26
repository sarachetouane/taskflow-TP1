package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.entities.dossierMedical.Ordonnance;
import ma.dentalTech.mvc.controllers.OrdonnanceController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class OrdonnancePanel extends JPanel {

    private final OrdonnanceController controller = new OrdonnanceController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtDate;
    private JTextField txtDossierMedicalId;
    private JTextField txtConsultationId;

    public OrdonnancePanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerOrdonnances();
    }

    private void initUI() {

        // ================= TABLE =================
        model = new DefaultTableModel(
                new Object[]{"ID", "Date", "Dossier Médical", "Consultation"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= FORM =================
        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Ordonnance"));

        txtDate = new JTextField();
        txtDossierMedicalId = new JTextField();
        txtConsultationId = new JTextField();

        form.add(new JLabel("Date (YYYY-MM-DD) :"));
        form.add(txtDate);

        form.add(new JLabel("ID Dossier Médical :"));
        form.add(txtDossierMedicalId);

        form.add(new JLabel("ID Consultation :"));
        form.add(txtConsultationId);

        // ================= BUTTONS =================
        JPanel buttons = new JPanel(new FlowLayout());

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouterOrdonnance());
        btnModifier.addActionListener(e -> modifierOrdonnance());
        btnSupprimer.addActionListener(e -> supprimerOrdonnance());

        buttons.add(btnAjouter);
        buttons.add(btnModifier);
        buttons.add(btnSupprimer);

        JPanel south = new JPanel(new BorderLayout());
        south.add(form, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);
    }

    // ================= LOGIQUE =================

    private void chargerOrdonnances() {
        model.setRowCount(0);
        List<Ordonnance> ordonnances = controller.getAllOrdonnances();

        for (Ordonnance o : ordonnances) {
            model.addRow(new Object[]{
                    o.getId(),
                    o.getDate(),
                    o.getDossierMedical() != null ? o.getDossierMedical().getId() : null,
                    o.getConsultation() != null ? o.getConsultation().getId() : null
            });
        }
    }

    private void ajouterOrdonnance() {
        try {
            Ordonnance o = buildOrdonnanceFromFields();
            controller.ajouterOrdonnance(o);
            chargerOrdonnances();
            clearFields();
            JOptionPane.showMessageDialog(this, "Ordonnance ajoutée ✅");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modifierOrdonnance() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        try {
            Ordonnance o = buildOrdonnanceFromFields();
            o.setId((Long) model.getValueAt(row, 0));
            controller.modifierOrdonnance(o);
            chargerOrdonnances();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void supprimerOrdonnance() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Supprimer cette ordonnance ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            controller.supprimerOrdonnance(id);
            chargerOrdonnances();
        }
    }

    private Ordonnance buildOrdonnanceFromFields() {
        Ordonnance o = new Ordonnance();

        o.setDate(LocalDate.parse(txtDate.getText()));

        DossierMedical dm = new DossierMedical();
        dm.setId(Long.parseLong(txtDossierMedicalId.getText()));
        o.setDossierMedical(dm);

        Consultation c = new Consultation();
        c.setId(Long.parseLong(txtConsultationId.getText()));
        o.setConsultation(c);

        return o;
    }

    private void clearFields() {
        txtDate.setText("");
        txtDossierMedicalId.setText("");
        txtConsultationId.setText("");
    }
}
