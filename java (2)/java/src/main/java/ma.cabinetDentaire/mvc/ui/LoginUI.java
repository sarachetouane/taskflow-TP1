package ma.cabinetDentaire.mvc.ui;

import ma.cabinetDentaire.entities.Utilisateur;
import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.mvc.controllers.AuthController;
import ma.cabinetDentaire.mvc.ui.palette.buttons.MyButton;
import ma.cabinetDentaire.mvc.ui.palette.fields.CustomPasswordField;
import ma.cabinetDentaire.mvc.ui.palette.fields.CustomTextField;
import ma.cabinetDentaire.mvc.ui.palette.utils.ImageTools;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.function.BiConsumer;

public class LoginUI extends JFrame {

    // ===== NOMS INCHANGÉS =====
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginBtn;
    private JButton cancelBtn;

    private JLabel lblErrGlobal;

    private final AuthController controller = new AuthController();

    // 🔴 MODIFIÉ (mais pas une méthode)
    private final BiConsumer<Libelle, List<String>> onSuccess;

    // 🔴 MODIFIÉ (signature uniquement)
    public LoginUI(BiConsumer<Libelle, List<String>> onSuccess) {
        this.onSuccess = onSuccess;

        setSize(600, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);

        setContentPane(buildRoot());
        setVisible(true);
    }

    // ======================================================
    // ACTIONS
    // ======================================================

    // ❌ NOM INCHANGÉ
    private void login(ActionEvent e) {

        lblErrGlobal.setText(" ");

        // 1️⃣ Authentification
        Utilisateur user = controller.authenticate(
                emailField.getText(),
                new String(passwordField.getPassword())
        );

        if (user == null) {
            lblErrGlobal.setText("Email ou mot de passe incorrect");
            return;
        }

        // 2️⃣ Rôle
        Libelle role = controller.getUserRole(user.getIdUser());

        // 3️⃣ Privilèges
        List<String> privileges =
                controller.getPrivilegesByUserId(user.getIdUser());

        // 4️⃣ Succès
        dispose();
        onSuccess.accept(role, privileges);
    }

    // ❌ NOM INCHANGÉ
    private void cancel(ActionEvent e) {
        dispose();
    }

    // ======================================================
    // ROOT
    // ======================================================

    // ❌ NOM INCHANGÉ
    private JPanel buildRoot() {
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(new Color(235, 238, 242));
        root.add(buildCard());
        return root;
    }

    // ======================================================
    // CARD
    // ======================================================

    // ❌ NOM INCHANGÉ
    private JPanel buildCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(460, 560));
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(new Color(210, 210, 210), 1, true));

        card.add(buildHeader(), BorderLayout.NORTH);
        card.add(buildCenterForm(), BorderLayout.CENTER);
        card.add(buildFooter(), BorderLayout.SOUTH);

        return card;
    }

    // ======================================================
    // HEADER
    // ======================================================

    // ❌ NOM INCHANGÉ
    private JPanel buildHeader() {

        JLabel icon = new JLabel(
                ImageTools.loadIcon("/static/icons/login.png", 90, 90)
        );

        JLabel title = new JLabel("Cabinet Dentaire");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel subtitle = new JLabel("Connexion à votre espace");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(25, 0, 10, 0));

        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(icon);
        header.add(Box.createVerticalStrut(10));
        header.add(title);
        header.add(subtitle);

        return header;
    }

    // ======================================================
    // CENTER FORM
    // ======================================================

    // ❌ NOM INCHANGÉ
    private JPanel buildCenterForm() {

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(25, 35, 20, 35));

        JPanel rowEmail = new JPanel();
        rowEmail.setOpaque(false);
        rowEmail.setLayout(new BoxLayout(rowEmail, BoxLayout.X_AXIS));

        JLabel iconUser = new JLabel(
                ImageTools.loadIcon("/static/icons/user.png", 36, 36)
        );
        iconUser.setBorder(new EmptyBorder(0, 0, 0, 12));

        emailField = new CustomTextField("Email");
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        rowEmail.add(iconUser);
        rowEmail.add(emailField);

        JPanel rowPass = new JPanel();
        rowPass.setOpaque(false);
        rowPass.setLayout(new BoxLayout(rowPass, BoxLayout.X_AXIS));
        rowPass.setBorder(new EmptyBorder(15, 0, 0, 0));

        JLabel iconPass = new JLabel(
                ImageTools.loadIcon("/static/icons/pass.png", 36, 36)
        );
        iconPass.setBorder(new EmptyBorder(0, 0, 0, 12));

        passwordField = new CustomPasswordField("Mot de passe");
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        rowPass.add(iconPass);
        rowPass.add(passwordField);

        lblErrGlobal = new JLabel(" ");
        lblErrGlobal.setForeground(new Color(200, 60, 60));
        lblErrGlobal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblErrGlobal.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblErrGlobal.setBorder(new EmptyBorder(15, 0, 0, 0));

        form.add(rowEmail);
        form.add(rowPass);
        form.add(lblErrGlobal);

        return form;
    }

    // ======================================================
    // FOOTER
    // ======================================================

    // ❌ NOM INCHANGÉ
    private JPanel buildFooter() {

        Font btnFont = new Font("Segoe UI", Font.BOLD, 16);

        loginBtn = new MyButton(
                "Connexion",
                ImageTools.loadIcon("/static/icons/connect.png", 26, 26),
                btnFont
        );
        loginBtn.setPreferredSize(new Dimension(180, 48));
        loginBtn.addActionListener(this::login);

        cancelBtn = new MyButton(
                "Annuler",
                ImageTools.loadIcon("/static/icons/cancel.png", 26, 26),
                btnFont
        );
        cancelBtn.setPreferredSize(new Dimension(140, 48));
        cancelBtn.addActionListener(this::cancel);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        footer.setOpaque(false);
        footer.add(loginBtn);
        footer.add(cancelBtn);

        return footer;
    }
}
