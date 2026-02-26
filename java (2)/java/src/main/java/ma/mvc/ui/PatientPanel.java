package ma.mvc.ui;

import ma.entities.classes.Patient;
import ma.entities.enums.Assurance;
import ma.entities.enums.Sexe;
import ma.mvc.controllers.PatientController;
import ma.service.PatientService;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class PatientPanel extends JPanel {

    // ===== Champs formulaire =====
    public JTextField txtNom, txtAdresse, txtTel, txtDateNaissance;

    // ===== Recherche =====
    public JTextField txtSearchId;
    public JButton btnSearch;

    public JComboBox<Sexe> comboSexe;
    public JComboBox<Assurance> comboAssurance;

    // ===== Boutons =====
    public JButton btnAdd, btnUpdate, btnDelete, btnRefresh, btnAntecedents;

    // ===== Table =====
    public JTable table;
    public DefaultTableModel model;

    // Controller et service
    private PatientController controller;
    private PatientService service;

    public PatientPanel() throws SQLException {
        // Layout principal
        setLayout(new BorderLayout(10, 10));

        // ================== PANEL RECHERCHE ==================
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Recherche"));
        searchPanel.add(new JLabel("ID Patient :"));
        txtSearchId = new JTextField(10);
        btnSearch = new JButton("Rechercher");
        searchPanel.add(txtSearchId);
        searchPanel.add(btnSearch);
        add(searchPanel, BorderLayout.NORTH);

        // ================== TABLE ==================
        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Date Naissance", "Sexe", "Adresse", "Téléphone", "Assurance"}, 0
        );
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================== FORMULAIRE ==================
        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Informations Patient"));
        form.setPreferredSize(new Dimension(300, 0));

        form.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        form.add(txtNom);

        form.add(new JLabel("Adresse :"));
        txtAdresse = new JTextField();
        form.add(txtAdresse);

        form.add(new JLabel("Téléphone :"));
        txtTel = new JTextField();
        form.add(txtTel);

        form.add(new JLabel("Date Naissance (yyyy-MM-dd) :"));
        txtDateNaissance = new JTextField();
        form.add(txtDateNaissance);

        form.add(new JLabel("Sexe :"));
        comboSexe = new JComboBox<>(Sexe.values());
        form.add(comboSexe);

        form.add(new JLabel("Assurance :"));
        comboAssurance = new JComboBox<>(Assurance.values());
        form.add(comboAssurance);

        add(form, BorderLayout.EAST);

        // ================== BOUTONS ==================
        JPanel buttons = new JPanel(new FlowLayout());
        btnAdd = new JButton("Ajouter");
        btnUpdate = new JButton("Modifier");
        btnDelete = new JButton("Supprimer");
        btnRefresh = new JButton("Actualiser");
        btnAntecedents = new JButton("Gérer antécédents");
        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnRefresh);
        buttons.add(btnAntecedents);
        add(buttons, BorderLayout.SOUTH);

        // ================== SERVICE ET CONTROLLER ==================
        service = new PatientService();
        controller = new PatientController(this, service);

        // ================== RECHERCHE ==================
        btnSearch.addActionListener(e -> {
            String idText = txtSearchId.getText().trim();
            if (idText.isEmpty()) {
                controller.refreshTable();
                return;
            }
            try {
                long id = Long.parseLong(idText);
                Patient p = service.getPatientById(id);
                model.setRowCount(0);
                if (p != null) {
                    model.addRow(new Object[]{
                            p.getIdPatient(),
                            p.getNom(),
                            p.getDateDeNaissance(),
                            p.getSexe(),
                            p.getAdresse(),
                            p.getTelephone(),
                            p.getAssurance()
                    });
                } else {
                    JOptionPane.showMessageDialog(this, "Patient introuvable !");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID invalide !");
            }
        });

        // ================== SELECTION TABLE ==================
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtNom.setText(model.getValueAt(row, 1).toString());
                    txtDateNaissance.setText(model.getValueAt(row, 2).toString());
                    comboSexe.setSelectedItem(model.getValueAt(row, 3));
                    txtAdresse.setText(model.getValueAt(row, 4).toString());
                    txtTel.setText(model.getValueAt(row, 5).toString());
                    comboAssurance.setSelectedItem(model.getValueAt(row, 6));
                }
            }
        });

        // ================== ANTÉCÉDENTS ==================
        // Dans la méthode PatientPanel() ou PatientUI(), là où vous définissez l'action :
        btnAntecedents.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Veuillez sélectionner un patient",
                        "Attention",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            Long idPatient = ((Number) model.getValueAt(row, 0)).longValue();

            // -----------------------------------------------------
            // 1. Créer le JDialog pour contenir le JPanel
            JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                    "Gestion des Antécédents | Patient ID: " + idPatient,
                    true); // 'true' rend le dialogue modal

            // 2. Créer le JPanel des antécédents
            PatientAntecedentPanel antecedentPanel = new PatientAntecedentPanel(idPatient);

            // 3. Ajouter le JPanel au JDialog
            dialog.getContentPane().add(antecedentPanel);

            // 4. Définir la taille et afficher
            dialog.setSize(750, 450); // Taille appropriée pour le panneau
            dialog.setLocationRelativeTo(this); // Centrer le dialogue par rapport au PatientPanel
            dialog.setVisible(true); // Afficher le JDialog
            // -----------------------------------------------------
        });
    }
}
