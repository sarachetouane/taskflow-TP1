package ma.dentalTech.mvc.ui.login;


import ma.dentalTech.mvc.ui.medecin.MedecinFrame;
import ma.dentalTech.mvc.ui.secretaire.SecretaireFrame;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("DentalTech - Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createForm(), BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createForm() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();

        JButton btnMedecin = new JButton("Login Médecin");
        JButton btnSecretaire = new JButton("Login Secrétaire");

        btnMedecin.addActionListener(e -> {
            dispose();
            new MedecinFrame().setVisible(true);
        });

        btnSecretaire.addActionListener(e -> {
            dispose();
            new SecretaireFrame().setVisible(true);
        });

        panel.add(new JLabel("Username"));
        panel.add(txtUser);
        panel.add(new JLabel("Password"));
        panel.add(txtPass);
        panel.add(btnMedecin);
        panel.add(btnSecretaire);

        return panel;
    }
}
