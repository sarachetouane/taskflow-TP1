package ma.mvc.ui;

import ma.entities.classes.Antecedent;
import ma.mvc.controllers.PatientAntecedentController;
import ma.service.AntecedentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientAntecedentFrame extends JFrame {

    private Long patientId;

    private JTable table;
    private DefaultTableModel model;

    private JComboBox<Antecedent> comboAntecedents;

    private JButton btnAdd, btnDelete;

    private PatientAntecedentController controller =
            new PatientAntecedentController();

    private AntecedentService antecedentService =
            new AntecedentService();

    public PatientAntecedentFrame(Long patientId) {
        this.patientId = patientId;

        setTitle("Gestion des antécédents | Patient ID = " + patientId);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Catégorie", "Risque"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);


        JPanel top = new JPanel(new FlowLayout());

        comboAntecedents = new JComboBox<>();
        loadAllAntecedents();

        btnAdd = new JButton("Ajouter au patient");

        top.add(new JLabel("Antécédent :"));
        top.add(comboAntecedents);
        top.add(btnAdd);

        add(top, BorderLayout.NORTH);

        JPanel bottom = new JPanel(new FlowLayout());

        btnDelete = new JButton("Supprimer du patient");
        bottom.add(btnDelete);

        add(bottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addAntecedent());
        btnDelete.addActionListener(e -> deleteAntecedent());

        loadAntecedentsPatient();
    }

    private void loadAntecedentsPatient() {
        model.setRowCount(0);

        for (Antecedent a : controller.loadAntecedents(patientId)) {
            model.addRow(new Object[]{
                    a.getId_Antecedent(),
                    a.getNom(),
                    a.getCategorie(),
                    a.getNiveauDeRisque()
            });
        }
    }

    private void loadAllAntecedents() {
        comboAntecedents.removeAllItems();
        for (Antecedent a : antecedentService.getAllAntecedents()) {
            comboAntecedents.addItem(a);
        }
    }

    private void addAntecedent() {
        Antecedent selected = (Antecedent) comboAntecedents.getSelectedItem();

        if (selected == null) return;

        controller.addAntecedent(patientId, selected.getId_Antecedent());
        loadAntecedentsPatient();
    }

    private void deleteAntecedent() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long antecedentId = Long.parseLong(
                model.getValueAt(row, 0).toString()
        );

        controller.removeAntecedent(patientId, antecedentId);
        loadAntecedentsPatient();
    }
}
