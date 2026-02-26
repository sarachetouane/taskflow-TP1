package ma.mvc.ui;

import ma.entities.classes.Antecedent;
import ma.mvc.controllers.PatientAntecedentController;
import ma.service.AntecedentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// Changement de JFrame à JPanel
public class PatientAntecedentPanel extends JPanel {

    private final Long patientId;

    private final PatientAntecedentController controller =
            new PatientAntecedentController();

    private final AntecedentService antecedentService =
            new AntecedentService();

    private JTable table;
    private DefaultTableModel model;

    private JComboBox<Antecedent> comboAntecedents;

    private JButton btnAdd, btnDelete;


    public PatientAntecedentPanel(Long patientId) {
        this.patientId = patientId;

        setLayout(new BorderLayout(10, 10));

        // --- Titre du Panel ---
        JLabel titleLabel = new JLabel("Gestion des antécédents | Patient ID = " + patientId, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel, BorderLayout.NORTH);


        // --- Table ---
        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Catégorie", "Risque"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);


        // --- Panneau d'Ajout (Haut) ---
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        top.setBorder(BorderFactory.createTitledBorder("Ajouter un antécédent"));

        comboAntecedents = new JComboBox<>();

        // 🚨 AJOUT DE LA TAILLE PRÉFÉRÉE AU JCOMBOBOX
        comboAntecedents.setPreferredSize(new Dimension(250, 30));

        loadAllAntecedents();

        btnAdd = new JButton("Ajouter au patient");
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);

        top.add(new JLabel("Antécédent :"));
        top.add(comboAntecedents);
        top.add(btnAdd);

        // --- Panneau de Suppression (Bas) ---
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5)); // Changement à CENTER pour centrer le bouton

        btnDelete = new JButton("Supprimer du patient");
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);

        bottom.add(btnDelete);


        // --- Panneau de Contrôle Global (Regroupement) ---
        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.add(top, BorderLayout.NORTH); // Ajout (ComboBox + Bouton Ajouter)
        controlPanel.add(bottom, BorderLayout.SOUTH); // Suppression (Bouton Supprimer)

        add(controlPanel, BorderLayout.SOUTH);


        // --- Actions ---
        btnAdd.addActionListener(e -> addAntecedent());
        btnDelete.addActionListener(e -> deleteAntecedent());

        loadAntecedentsPatient();
    }

    private void loadAntecedentsPatient() {
        model.setRowCount(0);
        try {
            for (Antecedent a : controller.loadAntecedents(patientId)) {
                model.addRow(new Object[]{
                        a.getId_Antecedent(),
                        a.getNom(),
                        a.getCategorie(),
                        a.getNiveauDeRisque()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des antécédents: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadAllAntecedents() {
        comboAntecedents.removeAllItems();
        try {
            for (Antecedent a : antecedentService.getAllAntecedents()) {
                comboAntecedents.addItem(a);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement de la liste des antécédents: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addAntecedent() {
        Antecedent selected = (Antecedent) comboAntecedents.getSelectedItem();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un antécédent.", "Attention", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            controller.addAntecedent(patientId, selected.getId_Antecedent());
            loadAntecedentsPatient();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Échec de l'ajout: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteAntecedent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un antécédent à supprimer dans le tableau.", "Attention", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Confirmez-vous la suppression de cet antécédent pour le patient ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Long antecedentId = ((Number) model.getValueAt(row, 0)).longValue();

                controller.removeAntecedent(patientId, antecedentId);
                loadAntecedentsPatient();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Échec de la suppression: " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Méthode main pour tester le Panel dans un JFrame conteneur
    public static void main(String[] args) {
        final Long TEST_PATIENT_ID = 42L;

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test Patient Antecedent Panel");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            PatientAntecedentPanel panel = new PatientAntecedentPanel(TEST_PATIENT_ID);
            frame.add(panel);

            // 🚨 Augmentation de la taille de la Frame pour le test
            frame.setSize(800, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}