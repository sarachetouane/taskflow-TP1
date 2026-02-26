package ma.cabinetDentaire.mvc.ui.admin;

import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.entities.enums.Sexe;
import ma.cabinetDentaire.mvc.controllers.SecretaireController;
import ma.cabinetDentaire.repository.modules.Secretaire.SecretaireRepositoryImpl;
import ma.cabinetDentaire.service.modules.SecretaireService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class SecretairePanel extends JPanel {

    private final SecretaireController controller;

    /* ===== SEARCH ===== */
    private JTextField txtRecherche;
    private JButton btnRecherche;

    /* ===== FORM ===== */
    private JTextField txtNom, txtEmail, txtAdresse, txtCin, txtTel;
    private JComboBox<Sexe> cbSexe;
    private JTextField txtDateNaissance;

    private JTextField txtLogin;
    private JPasswordField txtMotDePass;

    private JTextField txtSalaire, txtPrime, txtDateRecrutement, txtSoldeConge;
    private JTextField txtNumCNSS, txtCommission;

    private Long selectedId = null;

    /* ===== TABLE ===== */
    private JTable table;
    private DefaultTableModel model;

    public SecretairePanel() {

        controller = new SecretaireController(
                new SecretaireService(new SecretaireRepositoryImpl())
        );

        setLayout(new BorderLayout(10, 10));

        add(createSearchBar(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(10,10));
        center.add(createForm(), BorderLayout.NORTH);
        center.add(createTable(), BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
        add(createButtons(), BorderLayout.SOUTH);

        refreshTable();
    }

    /* ================= SEARCH BAR ================= */

    private JPanel createSearchBar() {

        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBorder(BorderFactory.createTitledBorder("Recherche Secrétaire"));

        txtRecherche = new JTextField(20);
        btnRecherche = new JButton("Rechercher");

        btnRecherche.addActionListener(e ->
                refreshTable(txtRecherche.getText().trim())
        );

        p.add(new JLabel("Nom / Login / CIN / ID :"));
        p.add(txtRecherche);
        p.add(btnRecherche);

        return p;
    }

    /* ================= FORM ================= */

    private JPanel createForm() {

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createTitledBorder("Formulaire Secrétaire"));

        JPanel pUser = new JPanel(new GridLayout(4, 4, 10, 10));
        pUser.setBorder(BorderFactory.createTitledBorder("Informations personnelles"));

        pUser.add(new JLabel("Nom"));
        pUser.add(txtNom = new JTextField());
        pUser.add(new JLabel("Email"));
        pUser.add(txtEmail = new JTextField());

        pUser.add(new JLabel("Adresse"));
        pUser.add(txtAdresse = new JTextField());
        pUser.add(new JLabel("CIN"));
        pUser.add(txtCin = new JTextField());

        pUser.add(new JLabel("Téléphone"));
        pUser.add(txtTel = new JTextField());
        pUser.add(new JLabel("Sexe"));
        pUser.add(cbSexe = new JComboBox<>(Sexe.values()));

        pUser.add(new JLabel("Date naissance"));
        pUser.add(txtDateNaissance = new JTextField("1990-01-01"));

        JPanel pLogin = new JPanel(new GridLayout(1, 4, 10, 10));
        pLogin.setBorder(BorderFactory.createTitledBorder("Authentification"));

        pLogin.add(new JLabel("Login"));
        pLogin.add(txtLogin = new JTextField());
        pLogin.add(new JLabel("Mot de passe"));
        pLogin.add(txtMotDePass = new JPasswordField());

        JPanel pStaff = new JPanel(new GridLayout(3, 4, 10, 10));
        pStaff.setBorder(BorderFactory.createTitledBorder("Informations professionnelles"));

        pStaff.add(new JLabel("Salaire"));
        pStaff.add(txtSalaire = new JTextField());
        pStaff.add(new JLabel("Prime"));
        pStaff.add(txtPrime = new JTextField());

        pStaff.add(new JLabel("Date recrutement"));
        pStaff.add(txtDateRecrutement = new JTextField("2024-01-01"));
        pStaff.add(new JLabel("Solde congé"));
        pStaff.add(txtSoldeConge = new JTextField("0"));

        pStaff.add(new JLabel("CNSS"));
        pStaff.add(txtNumCNSS = new JTextField());
        pStaff.add(new JLabel("Commission"));
        pStaff.add(txtCommission = new JTextField());

        main.add(pUser);
        main.add(pLogin);
        main.add(pStaff);

        return main;
    }

    /* ================= TABLE ================= */

    private JScrollPane createTable() {

        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Email", "CNSS"}, 0
        );

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                Long id = (Long) model.getValueAt(table.getSelectedRow(), 0);
                controller.trouverParId(id).ifPresent(this::fillForm);
            }
        });

        return new JScrollPane(table);
    }

    /* ================= BUTTONS ================= */

    private JPanel createButtons() {

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        JButton btnActualiser = new JButton("Actualiser");

        btnAjouter.addActionListener(e -> {
            controller.creer(getFromForm());
            refreshTable();
            clearForm();
        });

        btnModifier.addActionListener(e -> {
            Secretaire s = getFromForm();
            s.setIdUser(selectedId);
            controller.modifier(s);
            refreshTable();
        });

        btnSupprimer.addActionListener(e -> {
            if (selectedId != null) {
                controller.supprimer(selectedId);
                refreshTable();
                clearForm();
            }
        });

        btnActualiser.addActionListener(e -> refreshTable());

        JPanel p = new JPanel();
        p.add(btnAjouter);
        p.add(btnModifier);
        p.add(btnSupprimer);
        p.add(btnActualiser);

        return p;
    }

    /* ================= UTILS ================= */

    private void refreshTable() {
        refreshTable("");
    }

    private void refreshTable(String keyword) {

        model.setRowCount(0);

        List<Secretaire> list = controller.rechercherGlobal(keyword);

        for (Secretaire s : list) {
            model.addRow(new Object[]{
                    s.getIdUser(),
                    s.getNom(),
                    s.getEmail(),
                    s.getNumCNSS()
            });
        }
    }

    private Secretaire getFromForm() {

        return new Secretaire(
                selectedId,
                txtNom.getText(),
                txtEmail.getText(),
                txtAdresse.getText(),
                txtCin.getText(),
                txtTel.getText(),
                (Sexe) cbSexe.getSelectedItem(),
                txtLogin.getText(),
                new String(txtMotDePass.getPassword()),
                null,
                LocalDate.parse(txtDateNaissance.getText()),
                Double.parseDouble(txtSalaire.getText()),
                Double.parseDouble(txtPrime.getText()),
                LocalDate.parse(txtDateRecrutement.getText()),
                Integer.parseInt(txtSoldeConge.getText()),
                txtNumCNSS.getText(),
                Double.parseDouble(txtCommission.getText())
        );
    }

    private void fillForm(Secretaire s) {

        selectedId = s.getIdUser();

        txtNom.setText(s.getNom());
        txtEmail.setText(s.getEmail());
        txtAdresse.setText(s.getAdresse());
        txtCin.setText(s.getCin());
        txtTel.setText(s.getTel());
        cbSexe.setSelectedItem(s.getSexe());
        txtDateNaissance.setText(s.getDateNaissance().toString());

        txtLogin.setText(s.getLogin());
        txtMotDePass.setText(s.getMotDePass());

        txtSalaire.setText(s.getSalaire().toString());
        txtPrime.setText(s.getPrime().toString());
        txtDateRecrutement.setText(s.getDateRecrutement().toString());
        txtSoldeConge.setText(s.getSoldeConge().toString());

        txtNumCNSS.setText(s.getNumCNSS());
        txtCommission.setText(String.valueOf(s.getCommission()));
    }

    private void clearForm() {

        selectedId = null;

        txtNom.setText("");
        txtEmail.setText("");
        txtAdresse.setText("");
        txtCin.setText("");
        txtTel.setText("");
        txtLogin.setText("");
        txtMotDePass.setText("");
        txtSalaire.setText("");
        txtPrime.setText("");
        txtSoldeConge.setText("0");
        txtNumCNSS.setText("");
        txtCommission.setText("");
    }
}
