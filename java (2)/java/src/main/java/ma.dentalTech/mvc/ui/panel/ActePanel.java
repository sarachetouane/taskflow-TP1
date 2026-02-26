package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.Acte;
import ma.dentalTech.mvc.controllers.ActeController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ActePanel extends JPanel {

    private final ActeController controller = new ActeController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtLibelle;
    private JTextField txtCategorie;
    private JTextField txtPrix;

    public ActePanel() {
        setLayout(new BorderLayout());
        initUI();
        chargerActes();
    }

    private void initUI() {

        // ===== TABLE =====
        model = new DefaultTableModel(
                new Object[]{"ID", "Libellé", "Catégorie", "Prix"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== FORM =====
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));

        txtLibelle = new JTextField();
        txtCategorie = new JTextField();
        txtPrix = new JTextField();

        formPanel.add(new JLabel("Libellé"));
        formPanel.add(txtLibelle);
        formPanel.add(new JLabel("Catégorie"));
        formPanel.add(txtCategorie);
        formPanel.add(new JLabel("Prix"));
        formPanel.add(txtPrix);

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");

        formPanel.add(btnAjouter);
        formPanel.add(btnModifier);
        formPanel.add(btnSupprimer);

        add(formPanel, BorderLayout.SOUTH);

        // ===== EVENTS =====
        btnAjouter.addActionListener(e -> ajouterActe());
        btnModifier.addActionListener(e -> modifierActe());
        btnSupprimer.addActionListener(e -> supprimerActe());

        table.getSelectionModel().addListSelectionListener(e -> remplirFormulaire());
    }

    private void chargerActes() {
        model.setRowCount(0);
        List<Acte> actes = controller.getAllActes();
        for (Acte a : actes) {
            model.addRow(new Object[]{
                    a.getIdActe(),
                    a.getLibelle(),
                    a.getCategorie(),
                    a.getPrixDeBase()
            });
        }
    }

    private void ajouterActe() {
        String libelle = txtLibelle.getText().trim();
        String categorie = txtCategorie.getText().trim();
        String prixText = txtPrix.getText().trim();

        if (libelle.isEmpty() || categorie.isEmpty() || prixText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez remplir tous les champs !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double prix;
        try {
            prix = Double.parseDouble(prixText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Le prix doit être un nombre valide !",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        controller.ajouterActe(libelle, categorie, prix);
        chargerActes();
        viderFormulaire();
    }


    private void modifierActe() {
        int row = table.getSelectedRow();
        if (row != -1) {
            Long id = (Long) model.getValueAt(row, 0);
            controller.modifierActe(
                    id,
                    txtLibelle.getText(),
                    txtCategorie.getText(),
                    Double.parseDouble(txtPrix.getText())
            );
            chargerActes();
        }
    }

    private void supprimerActe() {
        int row = table.getSelectedRow();
        if (row != -1) {
            Long id = (Long) model.getValueAt(row, 0);
            controller.supprimerActe(id);
            chargerActes();
            viderFormulaire();
        }
    }

    private void remplirFormulaire() {
        int row = table.getSelectedRow();
        if (row != -1) {
            txtLibelle.setText(model.getValueAt(row, 1).toString());
            txtCategorie.setText(model.getValueAt(row, 2).toString());
            txtPrix.setText(model.getValueAt(row, 3).toString());
        }
    }

    private void viderFormulaire() {
        txtLibelle.setText("");
        txtCategorie.setText("");
        txtPrix.setText("");
    }
}
