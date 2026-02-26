package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.patient.Patient;
import ma.dentalTech.mvc.controllers.PatientController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PatientPanel extends JPanel {

    private final PatientController controller = new PatientController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtNom;
    private JTextField txtdateNaissance;
    private JTextField txtSexe;
    private JTextField txtAdresse;
    private JTextField txtTelephone;
    private JTextField txtAssurance;

    public PatientPanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerPatients();
    }

    private void initUI() {

        // ================= TABLE =================
        model = new DefaultTableModel(
                new Object[]{"ID", "Nom", "dateNaissance", "Sexe", "Téléphone"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= FORM =================
        JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Informations Patient"));

        txtNom = new JTextField();
        txtdateNaissance = new JTextField();
        txtSexe = new JTextField();
        txtAdresse = new JTextField();
        txtTelephone = new JTextField();
        txtAssurance = new JTextField();

        form.add(new JLabel("Nom :"));
        form.add(txtNom);

        form.add(new JLabel("Date Naissance (YYYY-MM-DD) :"));
        form.add(txtdateNaissance);

        form.add(new JLabel("Sexe :"));
        form.add(txtSexe);

        form.add(new JLabel("Adresse :"));
        form.add(txtAdresse);

        form.add(new JLabel("Téléphone :"));
        form.add(txtTelephone);

        form.add(new JLabel("Assurance :"));
        form.add(txtAssurance);

        // ================= BUTTONS =================
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouterPatient());
        btnModifier.addActionListener(e -> modifierPatient());
        btnSupprimer.addActionListener(e -> supprimerPatient());

        buttons.add(btnAjouter);
        buttons.add(btnModifier);
        buttons.add(btnSupprimer);

        // ================= SOUTH =================
        JPanel south = new JPanel(new BorderLayout());
        south.add(form, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);
    }


    private void chargerPatients() {
        model.setRowCount(0);
        List<Patient> patients = controller.getAllPatients();

        for (Patient p : patients) {
            model.addRow(new Object[]{
                    p.getIdPatient(),
                    p.getNom(),
                    p.getDateNaissance(),
                    p.getSexe(),
                    p.getTelephone()
            });
        }
    }

    private void ajouterPatient() {
        LocalDate dateNaissance = parseDateNaissance();
        if (dateNaissance == null) return;
  try{
        Patient p = new Patient();
        p.setNom(txtNom.getText().trim());
        p.setDateNaissance(dateNaissance);
        p.setSexe(txtSexe.getText().trim());
        p.setAdresse(txtAdresse.getText().trim());
        p.setTelephone(txtTelephone.getText().trim());
        p.setAssurance(txtAssurance.getText().trim());

        controller.ajouterPatient(p);
        chargerPatients();
        clearFields();

        JOptionPane.showMessageDialog(this, "Patient ajouté avec succès ✅");
    }
 catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modifierPatient() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un patient");
            return;
        }

        LocalDate dateNaissance = parseDateNaissance();
        if (dateNaissance == null) return;
           try{
        Patient p = new Patient();
        p.setIdPatient((Long) model.getValueAt(row, 0));
        p.setNom(txtNom.getText().trim());
        p.setDateNaissance(dateNaissance);
        p.setSexe(txtSexe.getText().trim());
        p.setAdresse(txtAdresse.getText().trim());
        p.setTelephone(txtTelephone.getText().trim());
        p.setAssurance(txtAssurance.getText().trim());

        controller.modifierPatient(p);
        chargerPatients();
        clearFields();

        JOptionPane.showMessageDialog(this, "Patient modifié avec succès ✅");


} catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void supprimerPatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un patient");
            return;
        }

        Long id = (Long) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "⚠️ Supprimer ce patient ?\nLes dossiers médicaux liés seront aussi supprimés.",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            controller.supprimerPatientById(id);
            chargerPatients();
        }
    }

    private void clearFields() {
        txtNom.setText("");
        txtdateNaissance.setText("");
        txtSexe.setText("");
        txtAdresse.setText("");
        txtTelephone.setText("");
        txtAssurance.setText("");
    }
    private LocalDate parseDateNaissance() {

        String dateText = txtdateNaissance.getText().trim();

        if (dateText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez saisir la date de naissance (YYYY-MM-DD)",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        try {
            return LocalDate.parse(dateText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Format de date invalide.\nExemple correct : 2004-11-15",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

}
