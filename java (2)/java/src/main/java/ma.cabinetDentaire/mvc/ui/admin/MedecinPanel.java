package ma.cabinetDentaire.mvc.ui.admin;

import ma.cabinetDentaire.entities.Medecin;
import ma.cabinetDentaire.entities.enums.Sexe;
import ma.cabinetDentaire.mvc.controllers.MedecinController;
import ma.cabinetDentaire.repository.modules.Medecin.MedecinRepositoryImpl;
import ma.cabinetDentaire.service.modules.MedecinService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class MedecinPanel extends JPanel {

    private final MedecinController controller;

    private JTextField txtNom, txtEmail, txtAdresse, txtCin, txtTel;
    private JComboBox<Sexe> cbSexe;
    private JTextField txtDateNaissance;

    private JTextField txtLogin;
    private JPasswordField txtMotDePass;

    private JTextField txtSalaire, txtPrime, txtDateRecrutement, txtSoldeConge, txtSpecialite;

    private Long selectedId = null;

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtRecherche;
    private JButton btnRecherche;

    public MedecinPanel() {

        controller = new MedecinController(
                new MedecinService(new MedecinRepositoryImpl())
        );

        setLayout(new BorderLayout(10, 10));

        add(createSearchBar(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(createForm(), BorderLayout.NORTH);
        center.add(createTable(), BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
        add(createButtons(), BorderLayout.SOUTH);

        refreshTable();
    }

    /* ================= FORMULAIRE ================= */

    private JPanel createForm() {

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createTitledBorder("Formulaire Médecin"));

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

        pUser.add(new JLabel("Date naissance (YYYY-MM-DD)"));
        pUser.add(txtDateNaissance = new JTextField());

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

        pStaff.add(new JLabel("Date recrutement (YYYY-MM-DD)"));
        pStaff.add(txtDateRecrutement = new JTextField());
        pStaff.add(new JLabel("Solde congé"));
        pStaff.add(txtSoldeConge = new JTextField("0"));

        pStaff.add(new JLabel("Spécialité"));
        pStaff.add(txtSpecialite = new JTextField());

        main.add(pUser);
        main.add(pLogin);
        main.add(pStaff);

        return main;
    }

    /* ================= RECHERCHE ================= */

    private JPanel createSearchBar() {

        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBorder(BorderFactory.createTitledBorder("Recherche Médecin"));

        txtRecherche = new JTextField(20);
        btnRecherche = new JButton("Rechercher");

        btnRecherche.addActionListener(e -> rechercher());

        p.add(new JLabel("Nom ou Spécialité :"));
        p.add(txtRecherche);
        p.add(btnRecherche);

        return p;
    }

    private void rechercher() {

        String keyword = txtRecherche.getText().trim();
        model.setRowCount(0);

        List<Medecin> resultats =
                keyword.isEmpty()
                        ? controller.lister()
                        : controller.rechercherParNom(keyword);

        if (resultats.isEmpty()) {
            resultats = controller.rechercherParSpecialite(keyword);
        }

        for (Medecin m : resultats) {
            model.addRow(new Object[]{
                    m.getIdUser(),
                    m.getNom(),
                    m.getEmail(),
                    m.getSpecialite()
            });
        }
    }

    /* ================= TABLE ================= */

    private JScrollPane createTable() {

        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Email", "Spécialité"}, 0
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

    /* ================= BOUTONS ================= */

    private JPanel createButtons() {

        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        JButton btnActualiser = new JButton("Actualiser");

        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());
        btnActualiser.addActionListener(e -> refreshTable());

        JPanel panel = new JPanel();
        panel.add(btnAjouter);
        panel.add(btnModifier);
        panel.add(btnSupprimer);
        panel.add(btnActualiser);

        return panel;
    }

    /* ================= ACTIONS ================= */

    private void ajouter() {
        if (!validateForm()) return;

        try {
            controller.creer(getMedecinFromForm());
            refreshTable();
            clearForm();
            showInfo("Médecin ajouté avec succès");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void modifier() {
        if (selectedId == null) {
            showError("Sélectionnez un médecin");
            return;
        }
        if (!validateForm()) return;

        try {
            Medecin m = getMedecinFromForm();
            m.setIdUser(selectedId);
            controller.modifier(m);
            refreshTable();
            showInfo("Médecin modifié");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void supprimer() {
        if (selectedId == null) {
            showError("Sélectionnez un médecin");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Confirmer la suppression ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            controller.supprimer(selectedId);
            refreshTable();
            clearForm();
        }
    }

    /* ================= VALIDATION ================= */

    private boolean validateForm() {

        if (txtNom.getText().isBlank()) return error("Nom obligatoire");
        if (txtEmail.getText().isBlank() || !txtEmail.getText().contains("@"))
            return error("Email invalide");
        if (txtLogin.getText().isBlank()) return error("Login obligatoire");
        if (txtMotDePass.getPassword().length < 8)
            return error("Mot de passe minimum 8 caractères");
        if (txtSpecialite.getText().isBlank())
            return error("Spécialité obligatoire");

        try {
            LocalDate.parse(txtDateNaissance.getText());
            LocalDate.parse(txtDateRecrutement.getText());
            Double.parseDouble(txtSalaire.getText());
            Double.parseDouble(txtPrime.getText());
            Integer.parseInt(txtSoldeConge.getText());
        } catch (Exception e) {
            return error("Format invalide (date ou nombre)");
        }

        return true;
    }

    private boolean error(String msg) {
        showError(msg);
        return false;
    }

    /* ================= UTILITAIRES ================= */

    private Medecin getMedecinFromForm() {

        return new Medecin(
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
                txtSpecialite.getText()
        );
    }

    private void fillForm(Medecin m) {

        selectedId = m.getIdUser();

        txtNom.setText(m.getNom());
        txtEmail.setText(m.getEmail());
        txtAdresse.setText(m.getAdresse());
        txtCin.setText(m.getCin());
        txtTel.setText(m.getTel());
        cbSexe.setSelectedItem(m.getSexe());
        txtDateNaissance.setText(m.getDateNaissance().toString());

        txtLogin.setText(m.getLogin());
        txtMotDePass.setText(m.getMotDePass());

        txtSalaire.setText(m.getSalaire().toString());
        txtPrime.setText(m.getPrime().toString());
        txtDateRecrutement.setText(m.getDateRecrutement().toString());
        txtSoldeConge.setText(m.getSoldeConge().toString());
        txtSpecialite.setText(m.getSpecialite());
    }

    private void refreshTable() {

        model.setRowCount(0);

        for (Medecin m : controller.lister()) {
            model.addRow(new Object[]{
                    m.getIdUser(),
                    m.getNom(),
                    m.getEmail(),
                    m.getSpecialite()
            });
        }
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
        txtSpecialite.setText("");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Information", JOptionPane.INFORMATION_MESSAGE);
    }
}
