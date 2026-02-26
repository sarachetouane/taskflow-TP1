package ma.dentalTech.mvc.ui.secretaire;

import ma.dentalTech.mvc.ui.panel.DossierMedicalPanel;
import ma.dentalTech.mvc.ui.panel.PatientPanel;
import ma.dentalTech.mvc.ui.panel.SituationFinancierePanel;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class SecretaireFrame extends JFrame {

    private JPanel contentPanel;
    private CardLayout cardLayout;
    private JButton currentSelectedButton;

    public SecretaireFrame() {
        setTitle("Espace Secrétaire - DentalTech");
        setSize(1400, 850);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= FIX GLASSPANE (IMPORTANT) =================
        JPanel glass = new JPanel();
        glass.setOpaque(false);
        setGlassPane(glass);
        glass.setVisible(false);
        // =============================================================

        add(createCustomTitleBar(), BorderLayout.NORTH);

        JPanel menuPanel = createMenu();
        menuPanel.setPreferredSize(new Dimension(220, 0));

        contentPanel = new JPanel(cardLayout = new CardLayout());

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        initializePanels();
        showPanel("patients");

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ======================= TITLE BAR =======================
    private JPanel createCustomTitleBar() {
        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setBackground(new Color(63, 81, 181));
        titleBar.setPreferredSize(new Dimension(getWidth(), 55));
        titleBar.setBorder(new EmptyBorder(0, 20, 0, 20));

        JLabel title = new JLabel("🦷 DentalTech - Espace Secrétaire");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(Color.WHITE);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        controls.setOpaque(false);

        JButton min = createControlButton("−", new Color(255, 193, 7));
        JButton max = createControlButton("□", new Color(76, 175, 80));
        JButton close = createControlButton("×", new Color(244, 67, 54));

        min.addActionListener(e -> setState(JFrame.ICONIFIED));
        max.addActionListener(e -> toggleMaximize());
        close.addActionListener(e -> System.exit(0));

        controls.add(min);
        controls.add(max);
        controls.add(close);

        titleBar.add(title, BorderLayout.WEST);
        titleBar.add(controls, BorderLayout.EAST);

        // Drag window
        MouseAdapter ma = new MouseAdapter() {
            Point p;
            public void mousePressed(MouseEvent e) { p = e.getPoint(); }
            public void mouseDragged(MouseEvent e) {
                Point l = getLocation();
                setLocation(l.x + e.getX() - p.x, l.y + e.getY() - p.y);
            }
        };
        titleBar.addMouseListener(ma);
        titleBar.addMouseMotionListener(ma);

        return titleBar;
    }

    private JButton createControlButton(String t, Color c) {
        JButton b = new JButton(t);
        b.setPreferredSize(new Dimension(35, 35));
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void toggleMaximize() {
        setExtendedState(
                getExtendedState() == JFrame.MAXIMIZED_BOTH
                        ? JFrame.NORMAL
                        : JFrame.MAXIMIZED_BOTH
        );
    }

    // ======================= MENU =======================
    private JPanel createMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(Color.WHITE);
        menu.setBorder(new MatteBorder(0, 0, 0, 1, new Color(220, 220, 220)));

        String[] labels = {
                "👥 Patients",
                "📁 Dossier Médical",
                "💰 Situation Financière"
        };

        String[] names = {"patients", "dm", "sf"};

        for (int i = 0; i < labels.length; i++) {
            JButton btn = createMenuButton(labels[i]);
            String panel = names[i];

            btn.addActionListener(e -> {
                showPanel(panel);
                selectMenuButton(btn);
            });

            menu.add(btn);

            if (i == 0) selectMenuButton(btn);
        }

        menu.add(Box.createVerticalGlue());

        JButton logout = createMenuButton("🚪 Déconnexion");
        logout.setBackground(new Color(244, 67, 54));
        logout.setForeground(Color.WHITE);
        logout.addActionListener(e -> System.exit(0));

        menu.add(logout);

        return menu;
    }

    private JButton createMenuButton(String text) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        b.setBackground(Color.WHITE);
        b.setBorder(new EmptyBorder(10, 20, 10, 20));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void selectMenuButton(JButton b) {
        if (currentSelectedButton != null) {
            currentSelectedButton.setBackground(Color.WHITE);
            currentSelectedButton.setForeground(Color.BLACK);
        }
        b.setBackground(new Color(63, 81, 181));
        b.setForeground(Color.WHITE);
        currentSelectedButton = b;
    }

    // ======================= PANELS =======================
    private void initializePanels() {
        contentPanel.add(new PatientPanel(), "patients");
        contentPanel.add(new DossierMedicalPanel(), "dm");
        contentPanel.add(new SituationFinancierePanel(), "sf");
    }

    private void showPanel(String name) {
        cardLayout.show(contentPanel, name);
    }

    // ======================= MAIN =======================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ignored) {}
            new SecretaireFrame();
        });
    }
}
