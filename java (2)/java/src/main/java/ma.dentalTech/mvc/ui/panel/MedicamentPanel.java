package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.Medicament;
import ma.dentalTech.mvc.controllers.MedicamentController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MedicamentPanel extends JPanel {

    private final MedicamentController controller = new MedicamentController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtNom;
    private JTextField txtLaboratoire;
    private JTextField txtType;
    private JTextField txtForme;
    private JTextField txtPrix;
    private JTextField txtStock;
    private JCheckBox chkRemboursable;
    private JTextArea txtDescription;

    public MedicamentPanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerMedicaments();
    }

    private void initUI() {

        // ================= TABLE =================
        model = new DefaultTableModel(
                new Object[]{"ID", "Nom", "Type", "Forme", "Prix", "Stock"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= FORM =================
        JPanel form = new JPanel(new GridLayout(8, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Médicament"));

        txtNom = new JTextField();
        txtLaboratoire = new JTextField();
        txtType = new JTextField();
        txtForme = new JTextField();
        txtPrix = new JTextField();
        txtStock = new JTextField();
        chkRemboursable = new JCheckBox();
        txtDescription = new JTextArea(3, 20);

        form.add(new JLabel("Nom :"));
        form.add(txtNom);

        form.add(new JLabel("Laboratoire :"));
        form.add(txtLaboratoire);

        form.add(new JLabel("Type :"));
        form.add(txtType);

        form.add(new JLabel("Forme :"));
        form.add(txtForme);

        form.add(new JLabel("Prix unitaire :"));
        form.add(txtPrix);

        form.add(new JLabel("Stock :"));
        form.add(txtStock);

        form.add(new JLabel("Remboursable :"));
        form.add(chkRemboursable);

        form.add(new JLabel("Description :"));
        form.add(new JScrollPane(txtDescription));

        // ================= BUTTONS =================
        JPanel buttons = new JPanel(new FlowLayout());

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouterMedicament());
        btnModifier.addActionListener(e -> modifierMedicament());
        btnSupprimer.addActionListener(e -> supprimerMedicament());

        buttons.add(btnAjouter);
        buttons.add(btnModifier);
        buttons.add(btnSupprimer);

        JPanel south = new JPanel(new BorderLayout());
        south.add(form, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);
    }

    // ================= LOGIQUE =================

    private void chargerMedicaments() {
        model.setRowCount(0);
        List<Medicament> medicaments = controller.getAllMedicaments();
        for (Medicament m : medicaments) {
            model.addRow(new Object[]{
                    m.getIdMdc(),
                    m.getNom(),
                    m.getType(),
                    m.getForme(),
                    m.getPrixUnitaire(),
                    m.getStock()
            });
        }
    }

    private void ajouterMedicament() {
        try {
            Medicament m = buildMedicamentFromFields();
            controller.ajouterMedicament(m);
            chargerMedicaments();
            clearFields();
            JOptionPane.showMessageDialog(this, "Médicament ajouté ✅");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modifierMedicament() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        try {
            Medicament m = buildMedicamentFromFields();
            m.setIdMdc((Long) model.getValueAt(row, 0));
            controller.modifierMedicament(m);
            chargerMedicaments();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void supprimerMedicament() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);
        controller.supprimerMedicament(id);
        chargerMedicaments();
    }

    private Medicament buildMedicamentFromFields() {
        Medicament m = new Medicament();
        m.setNom(txtNom.getText());
        m.setLaboratoire(txtLaboratoire.getText());
        m.setType(txtType.getText());
        m.setForme(txtForme.getText());
        m.setPrixUnitaire(Double.parseDouble(txtPrix.getText()));
        m.setStock(Integer.parseInt(txtStock.getText()));
        m.setRemboursable(chkRemboursable.isSelected());
        m.setDescription(txtDescription.getText());
        return m;
    }

    private void clearFields() {
        txtNom.setText("");
        txtLaboratoire.setText("");
        txtType.setText("");
        txtForme.setText("");
        txtPrix.setText("");
        txtStock.setText("");
        txtDescription.setText("");
        chkRemboursable.setSelected(false);
    }
}
