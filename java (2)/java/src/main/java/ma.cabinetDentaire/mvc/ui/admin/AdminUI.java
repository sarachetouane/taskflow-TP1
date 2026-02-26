package ma.cabinetDentaire.mvc.ui.admin;

import ma.cabinetDentaire.App;
import ma.cabinetDentaire.mvc.ui.LoginUI;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminUI extends JFrame {

    private final List<String> privileges;
    private final String nomUser;
    private final String role;

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private AdminPanel adminPanel;
    private MedecinPanel medecinPanel;
    private SecretairePanel secretairePanel;
    private RolePrivilegePanel rolePrivilegePanel;

    // 🎨 Couleurs (comme SwingDashboardSecretaire)
    private static final Color SIDEBAR_COLOR = new Color(44, 62, 80);
    private static final Color BUTTON_COLOR = new Color(52, 73, 94);
    private static final Color HEADER_COLOR = Color.WHITE;

    public AdminUI(List<String> privileges, String nomUser, String role) {
        this.privileges = privileges;
        this.nomUser = nomUser;
        this.role = role;

        setTitle("Administration - Cabinet Dentaire");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);
        add(createContent(), BorderLayout.CENTER);
        setJMenuBar(buildMenuBar());
        setVisible(true);
    }

    // ================= HEADER =================
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_COLOR);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        header.setPreferredSize(new Dimension(0, 60));

        JLabel title = new JLabel("Cabinet Dentaire – Administration");
        title.setFont(new Font("Arial Black", Font.BOLD, 18));
        title.setForeground(new Color(41, 128, 185));
        title.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        JLabel user = new JLabel("👤 " + "Mrabet" + " | " + role);
        user.setFont(new Font("Arial", Font.PLAIN, 14));
        user.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 15));



        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        right.setBackground(HEADER_COLOR);
        right.add(user);


        header.add(title, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        return header;
    }

    // ================= SIDEBAR =================
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel menu = new JLabel("NAVIGATION");
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Arial", Font.BOLD, 14));
        menu.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(menu);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        sidebar.add(createSidebarButton("👨‍💼 Admins", "ADMINS"));
        sidebar.add(createSidebarButton("🩺 Médecins", "MEDECINS"));
        sidebar.add(createSidebarButton("🧾 Secrétaires", "SECRETAIRES"));
        sidebar.add(createSidebarButton("🔐 Rôles & Privilèges", "PRIVILEGES"));

        return sidebar;
    }

    private JButton createSidebarButton(String text, String card) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(220, 45));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(BUTTON_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btn.addActionListener(e -> cardLayout.show(contentPanel, card));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(60, 80, 100));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(BUTTON_COLOR);
            }
        });

        return btn;
    }

    // ================= CONTENT =================
    private JPanel createContent() {

        adminPanel = new AdminPanel();
        medecinPanel = new MedecinPanel();
        secretairePanel = new SecretairePanel();
        rolePrivilegePanel = new RolePrivilegePanel();

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        contentPanel.add(adminPanel, "ADMINS");
        contentPanel.add(medecinPanel, "MEDECINS");
        contentPanel.add(secretairePanel, "SECRETAIRES");
        contentPanel.add(rolePrivilegePanel, "PRIVILEGES");

        cardLayout.show(contentPanel, "ADMINS");
        return contentPanel;
    }
    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu session = new JMenu("Session");
        JMenuItem logout = new JMenuItem("Logout");
        logout.addActionListener(e -> {
            dispose();
            new ma.cabinetDentaire.mvc.ui.LoginUI(App::onLoginSuccess) .setVisible(true);
        });
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));
        session.add(logout);
        session.add(exit);
        bar.add(session);
        return bar;
    }

    // ================= GETTERS =================
    public AdminPanel getAdminPanel() {
        return adminPanel;
    }
}
