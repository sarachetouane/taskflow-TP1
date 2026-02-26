package ma.dentalTech.mvc.ui.panel;

import ma.dentalTech.entities.dossierMedical.*;
import ma.dentalTech.mvc.controllers.SituationFinanciereController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SituationFinancierePanel extends JPanel {

    private final SituationFinanciereController controller = new SituationFinanciereController();
    private final DefaultTableModel model;
    private JTable table;

    private JTextField txtTotalActes;
    private JTextField txtTotalPaye;
    private JTextField txtReste;
    private JTextField txtStatut;
    private JTextField txtEnvironnement;
    private JTextField txtDossierMedicalId;

    public SituationFinancierePanel() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"ID", "Total Actes", "Total Payé", "Reste", "Statut", "Environnement", "Dossier Medical"},
                0
        );

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(createFormPanel(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        addTableListener();
        loadData();
    }

    /* ================= FORM ================= */

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        txtTotalActes = new JTextField();
        txtTotalPaye = new JTextField();
        txtReste = new JTextField();
        txtStatut = new JTextField();
        txtEnvironnement = new JTextField();
        txtDossierMedicalId = new JTextField();

        panel.add(new JLabel("Total des actes"));
        panel.add(txtTotalActes);

        panel.add(new JLabel("Total payé"));
        panel.add(txtTotalPaye);

        panel.add(new JLabel("Reste / Crédit"));
        panel.add(txtReste);

        panel.add(new JLabel("Statut"));
        panel.add(txtStatut);

        panel.add(new JLabel("Environnement"));
        panel.add(txtEnvironnement);

        panel.add(new JLabel("Dossier Medical ID"));
        panel.add(txtDossierMedicalId);

        return panel;
    }

    /* ================= BUTTONS ================= */

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        JButton btnClear = new JButton("Nouveau");

        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());
        btnClear.addActionListener(e -> clearFields());

        panel.add(btnAjouter);
        panel.add(btnModifier);
        panel.add(btnSupprimer);
        panel.add(btnClear);

        return panel;
    }

    /* ================= ACTIONS ================= */

    private void ajouter() {
        if (!validateFields()) return;

        SituationFinanciere sf = buildSituation(null);
        controller.ajouter(sf);
        loadData();
        clearFields();
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showMessage("Choisis une ligne");
            return;
        }

        if (!validateFields()) return;

        Long id = (Long) model.getValueAt(row, 0);
        SituationFinanciere sf = buildSituation(id);
        controller.modifier(sf);
        loadData();
        clearFields();
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showMessage("Choisis une ligne");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "tu es sur de supprimer ",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        Long id = (Long) model.getValueAt(row, 0);
        controller.supprimer(id);
        loadData();
        clearFields();
    }

    /* ================= UTILS ================= */

    private SituationFinanciere buildSituation(Long id) {
        SituationFinanciere sf = new SituationFinanciere();
        sf.setId(id);

        sf.setTotalDesActes(Double.parseDouble(txtTotalActes.getText().trim()));
        sf.setTotalPaye(Double.parseDouble(txtTotalPaye.getText().trim()));
        sf.setReste(Double.parseDouble(txtReste.getText().trim()));
        sf.setStatut(txtStatut.getText());
        sf.setEnvironnement(txtEnvironnement.getText());

        DossierMedical dm = new DossierMedical();
        dm.setId(Long.parseLong(txtDossierMedicalId.getText().trim()));
        sf.setDossierMedical(dm);

        return sf;
    }

    private void loadData() {
        model.setRowCount(0);
        for (SituationFinanciere sf : controller.getAll()) {
            model.addRow(new Object[]{
                    sf.getId(),
                    sf.getTotalDesActes(),
                    sf.getTotalPaye(),
                    sf.getReste(),
                    sf.getStatut(),
                    sf.getEnvironnement(),
                    sf.getDossierMedical() != null ? sf.getDossierMedical().getId() : null
            });
        }
    }

    private void clearFields() {
        txtTotalActes.setText("");
        txtTotalPaye.setText("");
        txtReste.setText("");
        txtStatut.setText("");
        txtEnvironnement.setText("");
        txtDossierMedicalId.setText("");
        table.clearSelection();
    }

    private void addTableListener() {
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            txtTotalActes.setText(model.getValueAt(row, 1).toString());
            txtTotalPaye.setText(model.getValueAt(row, 2).toString());
            txtReste.setText(model.getValueAt(row, 3).toString());
            txtStatut.setText(model.getValueAt(row, 4).toString());
            txtEnvironnement.setText(model.getValueAt(row, 5).toString());

            Object dossierId = model.getValueAt(row, 6);
            txtDossierMedicalId.setText(dossierId != null ? dossierId.toString() : "");
        });
    }

    private boolean validateFields() {

        if (txtTotalActes.getText().trim().isEmpty()
                || txtTotalPaye.getText().trim().isEmpty()
                || txtReste.getText().trim().isEmpty()
                || txtDossierMedicalId.getText().trim().isEmpty()) {

            showMessage("les champs sont numériques ");
            return false;
        }

        try {
            Double.parseDouble(txtTotalActes.getText().trim());
            Double.parseDouble(txtTotalPaye.getText().trim());
            Double.parseDouble(txtReste.getText().trim());
            Long.parseLong(txtDossierMedicalId.getText().trim());
        } catch (NumberFormatException e) {
            showMessage("ereur de champs");
            return false;
        }

        return true;
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
