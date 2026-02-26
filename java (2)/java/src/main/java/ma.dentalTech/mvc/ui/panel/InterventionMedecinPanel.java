package ma.dentalTech.mvc.ui.panel;
import ma.dentalTech.entities.dossierMedical.InterventionMedecin;
import ma.dentalTech.mvc.controllers.InterventionMedecinController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InterventionMedecinPanel extends JPanel {

    private final InterventionMedecinController controller = new InterventionMedecinController();

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtPrix, txtDent, txtConsultation, txtActe;

    public InterventionMedecinPanel() {
        setLayout(new BorderLayout());
        initForm();
        initTable();
        loadData();
    }

    private void initForm() {
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        txtPrix = new JTextField();
        txtDent = new JTextField();
        txtConsultation = new JTextField();
        txtActe = new JTextField();

        JButton btnAdd = new JButton("Ajouter");
        JButton btnDelete = new JButton("Supprimer");

        form.add(new JLabel("Prix Patient"));
        form.add(txtPrix);
        form.add(new JLabel("Num Dent"));
        form.add(txtDent);
        form.add(new JLabel("ID Consultation"));
        form.add(txtConsultation);
        form.add(new JLabel("ID Acte"));
        form.add(txtActe);

        form.add(btnAdd);
        form.add(btnDelete);

        btnAdd.addActionListener(e -> addIntervention());
        btnDelete.addActionListener(e -> deleteIntervention());

        add(form, BorderLayout.NORTH);
    }

    private void initTable() {
        model = new DefaultTableModel(
                new String[]{"ID", "Prix", "Dent", "Consultation", "Acte"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadData() {
        model.setRowCount(0);
        List<InterventionMedecin> list = controller.getAll();
        for (InterventionMedecin im : list) {
            model.addRow(new Object[]{
                    im.getIdIM(),
                    im.getprixDePatient(),
                    im.getNumDent(),
                    im.getConsultationId(),
                    im.getActeId()
            });
        }
    }

    private void addIntervention() {
        try {
            controller.create(
                    Double.parseDouble(txtPrix.getText()),
                    Integer.parseInt(txtDent.getText()),
                    Long.parseLong(txtConsultation.getText()),
                    Long.parseLong(txtActe.getText())
            );
            loadData();
            JOptionPane.showMessageDialog(this, "Intervention ajoutée");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteIntervention() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Long id = (Long) model.getValueAt(row, 0);
        controller.delete(id);
        loadData();
    }
}
