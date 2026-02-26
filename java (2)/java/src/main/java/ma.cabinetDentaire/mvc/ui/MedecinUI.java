package ma.cabinetDentaire.mvc.ui;

import ma.cabinetDentaire.App;
import ma.mvc.ui.SwingDashboardmedecin;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MedecinUI extends JFrame {

    private final List<String> privileges;
    private final String nomUser;
    private final String role;

    public MedecinUI(List<String> privileges, String nomUser, String role) {
        this.privileges = privileges;
        this.nomUser = nomUser;
        this.role = role;

        setTitle("Espace Médecin");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setJMenuBar(buildMenuBar());
        buildUI();

        // -------------------- Si rôle = MEDECIN, ouvrir le Dashboard --------------------
        if ("MEDECIN".equalsIgnoreCase(role)) {
            SwingUtilities.invokeLater(() -> {
                dispose(); // ferme la fenêtre MedecinUI
                new SwingDashboardmedecin(); // ouvre le Dashboard complet
            });
        }
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());

        // ===== Header =====
        JLabel header = new JLabel(
                "👤 " + nomUser + " | 🩺 " + role,
                SwingConstants.CENTER
        );
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        // ===== Privileges =====
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        area.append("Mes privilèges :\n\n");
        for (String p : privileges) {
            area.append("• " + p + "\n");
        }

        root.add(header, BorderLayout.NORTH);
        root.add(new JScrollPane(area), BorderLayout.CENTER);

        add(root);
    }
    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu session = new JMenu("Session");

        JMenuItem logout = new JMenuItem("Logout");
        logout.addActionListener(e -> {
            dispose();
            new ma.cabinetDentaire.mvc.ui.LoginUI(App::onLoginSuccess)
                    .setVisible(true);
        });

        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));

        session.add(logout);
        session.add(exit);
        bar.add(session);
        return bar;
    }

    // -------------------- Main pour test --------------------
    public static void main(String[] args) {
        // Exemple de test avec des privilèges fictifs
        List<String> testPrivileges = List.of("Voir RDV", "Modifier RDV", "Accéder Agenda");
        String testNom = "Dr. Roudani";
        String testRole = "MEDECIN";

        SwingUtilities.invokeLater(() -> new MedecinUI(testPrivileges, testNom, testRole));
    }
}
