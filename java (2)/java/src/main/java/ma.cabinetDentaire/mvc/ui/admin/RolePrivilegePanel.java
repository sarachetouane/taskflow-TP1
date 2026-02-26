package ma.cabinetDentaire.mvc.ui.admin;

import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.mvc.controllers.RolePrivilegeController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RolePrivilegePanel extends JPanel {

    private final RolePrivilegeController controller;

    private JComboBox<Libelle> cbRoles;
    private JTextField txtPrivilege;
    private JTable table;
    private DefaultTableModel model;

    public RolePrivilegePanel() {

        controller = new RolePrivilegeController();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createTitledBorder("Gestion des privilèges"));

        add(createTop(), BorderLayout.NORTH);
        add(createTable(), BorderLayout.CENTER);
        add(createButtons(), BorderLayout.SOUTH);
    }

    // ================= TOP =================
    private JPanel createTop() {

        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));

        p.add(new JLabel("Rôle :"));
        cbRoles = new JComboBox<>(Libelle.values());
        cbRoles.addActionListener(e -> refreshTable());
        p.add(cbRoles);

        return p;
    }

    // ================= TABLE =================
    private JScrollPane createTable() {

        model = new DefaultTableModel(
                new String[]{"Privilège"}, 0
        );

        table = new JTable(model);
        return new JScrollPane(table);
    }

    // ================= BUTTONS =================
    private JPanel createButtons() {

        JPanel p = new JPanel(new FlowLayout());

        txtPrivilege = new JTextField(20);
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnSupprimer = new JButton("Supprimer");

        btnAjouter.addActionListener(e -> ajouterPrivilege());
        btnSupprimer.addActionListener(e -> supprimerPrivilege());

        p.add(new JLabel("Privilège :"));
        p.add(txtPrivilege);
        p.add(btnAjouter);
        p.add(btnSupprimer);

        return p;
    }

    // ================= LOGIQUE =================
    private void refreshTable() {

        model.setRowCount(0);

        Long roleId = getSelectedRoleId();
        List<String> privileges = controller.chargerPrivileges(roleId);

        for (String p : privileges) {
            model.addRow(new Object[]{p});
        }
    }

    private void ajouterPrivilege() {

        String privilege = txtPrivilege.getText().trim();
        if (privilege.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Le champ privilège est vide");
            return;
        }

        try {
            controller.ajouterPrivilege(getSelectedRoleId(), privilege);
            refreshTable();
            txtPrivilege.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void supprimerPrivilege() {

        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Sélectionnez un privilège");
            return;
        }

        String privilege = model.getValueAt(row, 0).toString();

        controller.supprimerPrivilege(getSelectedRoleId(), privilege);
        refreshTable();
    }

    // ================= UTILS =================
    private Long getSelectedRoleId() {

        Libelle role = (Libelle) cbRoles.getSelectedItem();

        return switch (role) {
            case MEDECIN -> 1L;
            case SECRETAIRE -> 2L;
            case ADMIN-> 3L;
        };
    }
}
