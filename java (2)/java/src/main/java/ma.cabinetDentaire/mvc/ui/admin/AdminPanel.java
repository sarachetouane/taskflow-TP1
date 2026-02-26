package ma.cabinetDentaire.mvc.ui.admin;

import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.entities.enums.Sexe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class AdminPanel extends JPanel {


    private JTextField txtRecherche;
    private JButton btnRecherche;

    private JTextField txtId;
    private JTextField txtNom;
    private JTextField txtEmail;
    private JTextField txtAdresse;
    private JTextField txtCin;
    private JTextField txtTel;
    private JTextField txtLogin;
    private JPasswordField txtMotDePass;
    private JComboBox<Sexe> cbSexe;
    private JTextField txtDateNaissance;



    private JButton btnAjouter;
    private JButton btnModifier;
    private JButton btnSupprimer;
    private JButton btnActualiser;



    private JTable table;
    private DefaultTableModel model;
    private List<Admin> admins;

    public AdminPanel() {


        setLayout(new BorderLayout(10, 10));

        add(createSearchBar(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(createForm(), BorderLayout.NORTH);
        center.add(createTable(), BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
        add(createButtons(), BorderLayout.SOUTH);
        refreshTable();
    }





    private JPanel createForm() {

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createTitledBorder("Formulaire Administrateur"));


        JPanel pPerso = new JPanel(new GridLayout(4, 4, 10, 5));
        pPerso.setBorder(BorderFactory.createTitledBorder("Informations personnelles"));

        txtId = new JTextField();
        txtId.setEnabled(false);

        txtNom = new JTextField();
        txtEmail = new JTextField();
        txtAdresse = new JTextField();
        txtCin = new JTextField();
        txtTel = new JTextField();
        cbSexe = new JComboBox<>(Sexe.values());
        txtDateNaissance = new JTextField("1990-01-01");

        pPerso.add(new JLabel("ID"));
        pPerso.add(txtId);
        pPerso.add(new JLabel("Nom"));
        pPerso.add(txtNom);

        pPerso.add(new JLabel("Email"));
        pPerso.add(txtEmail);
        pPerso.add(new JLabel("Adresse"));
        pPerso.add(txtAdresse);

        pPerso.add(new JLabel("CIN"));
        pPerso.add(txtCin);
        pPerso.add(new JLabel("Téléphone"));
        pPerso.add(txtTel);

        pPerso.add(new JLabel("Sexe"));
        pPerso.add(cbSexe);
        pPerso.add(new JLabel("Date naissance"));
        pPerso.add(txtDateNaissance);


        JPanel pAuth = new JPanel(new GridLayout(1, 4, 10, 5));
        pAuth.setBorder(BorderFactory.createTitledBorder("Authentification"));

        txtLogin = new JTextField();
        txtMotDePass = new JPasswordField();

        pAuth.add(new JLabel("Login"));
        pAuth.add(txtLogin);
        pAuth.add(new JLabel("Mot de passe"));
        pAuth.add(txtMotDePass);


        main.add(pPerso);
        main.add(pAuth);

        return main;
    }



    private JPanel createSearchBar() {

        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBorder(BorderFactory.createTitledBorder("Recherche"));

        txtRecherche = new JTextField(20);
        btnRecherche = new JButton("Rechercher");

        p.add(new JLabel("Nom ou Email :"));
        p.add(txtRecherche);
        p.add(btnRecherche);

        return p;
    }
    private JScrollPane createTable() {

        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Email", "Login", "Téléphone"}, 0
        );

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                Admin a = admins.get(table.getSelectedRow());

                txtId.setText(String.valueOf(a.getIdUser()));
                txtNom.setText(a.getNom());
                txtEmail.setText(a.getEmail());
                txtAdresse.setText(a.getAdresse());
                txtCin.setText(a.getCin());
                txtTel.setText(a.getTel());
                txtLogin.setText(a.getLogin());
                txtMotDePass.setText(a.getMotDePass());
                cbSexe.setSelectedItem(a.getSexe());
                txtDateNaissance.setText(a.getDateNaissance().toString());
            }
        });

        return new JScrollPane(table);
    }



    private JPanel createButtons() {

        JPanel panel = new JPanel();

        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnActualiser = new JButton("Actualiser");

        panel.add(btnAjouter);
        panel.add(btnModifier);
        panel.add(btnSupprimer);
        panel.add(btnActualiser);

        return panel;
    }



    public Admin getAdminFromForm() {

        Admin admin = new Admin();

        if (!txtId.getText().isBlank()) {
            admin.setIdUser(Long.parseLong(txtId.getText()));
        }

        admin.setNom(txtNom.getText());
        admin.setEmail(txtEmail.getText());
        admin.setAdresse(txtAdresse.getText());
        admin.setCin(txtCin.getText());
        admin.setTel(txtTel.getText());
        admin.setLogin(txtLogin.getText());
        admin.setMotDePass(new String(txtMotDePass.getPassword()));
        admin.setSexe((Sexe) cbSexe.getSelectedItem());
        admin.setDateNaissance(LocalDate.parse(txtDateNaissance.getText()));

        return admin;
    }

    public void clearForm() {
        txtId.setText("");
        txtNom.setText("");
        txtEmail.setText("");
        txtAdresse.setText("");
        txtCin.setText("");
        txtTel.setText("");
        txtLogin.setText("");
        txtMotDePass.setText("");
        txtDateNaissance.setText("1990-01-01");
        cbSexe.setSelectedIndex(0);

    }

    public void setAdmins(List<Admin> admins) {

        this.admins = admins;
        model.setRowCount(0);

        for (Admin a : admins) {
            model.addRow(new Object[]{
                    a.getIdUser(),
                    a.getNom(),
                    a.getEmail(),
                    a.getLogin(),
                    a.getTel()
            });
        }
    }

    public Long getSelectedAdminId() {
        int row = table.getSelectedRow();
        if (row == -1) return null;
        return (Long) model.getValueAt(row, 0);
    }
    public void refreshTable() {
        if (admins == null) return;

        model.setRowCount(0);
        for (Admin a : admins) {
            model.addRow(new Object[]{
                    a.getIdUser(),
                    a.getNom(),
                    a.getEmail(),
                    a.getLogin(),
                    a.getTel()
            });
        }
    }

    public JButton getBtnAjouter() { return btnAjouter; }
    public JButton getBtnModifier() { return btnModifier; }
    public JButton getBtnSupprimer() { return btnSupprimer; }
    public JButton getBtnActualiser() { return btnActualiser; }
    public JButton getBtnRecherche() { return btnRecherche; }
    public String getRechercheText() { return txtRecherche.getText(); }






}
