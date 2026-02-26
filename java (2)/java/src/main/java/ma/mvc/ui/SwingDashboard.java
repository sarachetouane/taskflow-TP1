package ma.mvc.ui;

import ma.cabinetDentaire.App;
import ma.dentalTech.mvc.ui.panel.DossierMedicalPanel;
import ma.dentalTech.mvc.ui.panel.SituationFinancierePanel;
import ma.repository.FactureRepository;
import ma.repository.RendezvousRepositoryImpl;
//import ma.utils.MainApp;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class SwingDashboard extends JFrame {

    private JPanel contentPanel;

    private static final Color SIDEBAR_COLOR = new Color(44, 62, 80);
    private static final Color BUTTON_COLOR = new Color(52, 73, 94);
    private static final Color HEADER_COLOR = Color.WHITE;

    // Chemin vers l'image de fond (à changer selon ton PC)
    private static final String BACKGROUND_IMAGE_PATH = "C:\\Users\\Lenovo\\Downloads\\backinch.jpg";

    public SwingDashboard() {
        setTitle("Secrétariat Médical - Dashboard Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        // Panel central avec image de fond
        contentPanel = new BackgroundPanel(BACKGROUND_IMAGE_PATH);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(contentPanel, BorderLayout.CENTER);

        loadDefaultContent();
        setJMenuBar(buildMenuBar());

        setVisible(true);
    }

    /** Header avec logo, photo, notifications et déconnexion */
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_COLOR);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        // Logo + texte
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        logoPanel.setBackground(HEADER_COLOR);
        String cheminLogo = "C:\\Users\\Lenovo\\Downloads\\logoinch.jpg.jpeg";
        ImageIcon logoIcon = new ImageIcon(cheminLogo);
        Image logoImg = logoIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(logoImg);
        JLabel logoLabel = new JLabel(logoIcon);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(HEADER_COLOR);
        JLabel clinicName = new JLabel("Sourire Santé");
        clinicName.setFont(new Font("Arial Black", Font.BOLD, 18));
        clinicName.setForeground(new Color(41, 128, 185));
        JLabel slogan = new JLabel("Bright Smiles, Healthy Lives");
        slogan.setFont(new Font("Arial", Font.PLAIN, 12));
        slogan.setForeground(new Color(80, 80, 80));
        textPanel.add(clinicName);
        textPanel.add(slogan);

        logoPanel.add(logoLabel);
        logoPanel.add(textPanel);
        header.add(logoPanel, BorderLayout.WEST);

        // Photo utilisateur + notifications + déconnexion
        JPanel userInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        userInfo.setBackground(HEADER_COLOR);

        String cheminAvatar = "C:\\Users\\Lenovo\\Downloads\\secr.jpg.jpeg";
        ImageIcon avatarIcon = new ImageIcon(cheminAvatar);
        Image avatarImg = avatarIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        avatarIcon = new ImageIcon(avatarImg);
        JLabel userPhoto = new JLabel(avatarIcon);

        JLabel userName = new JLabel("Secrétaire A. LAHLOU");
        userName.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnNotif = new JButton("🔔");
        btnNotif.setFont(new Font("Arial", Font.BOLD, 14));
        btnNotif.setFocusPainted(false);
        btnNotif.setBackground(new Color(52, 152, 219));
        btnNotif.setForeground(Color.WHITE);
        btnNotif.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        btnNotif.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Vous avez 3 notifications !", "Notifications", JOptionPane.INFORMATION_MESSAGE));




        userInfo.add(userName);
        userInfo.add(userPhoto);
        userInfo.add(btnNotif);


        header.add(userInfo, BorderLayout.EAST);
        header.setPreferredSize(new Dimension(800, 60));
        return header;
    }

    /** Sidebar avec menus */
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel menuTitle = new JLabel("NAVIGATION");
        menuTitle.setFont(new Font("Arial", Font.BOLD, 14));
        menuTitle.setForeground(new Color(236, 240, 241));
        menuTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(menuTitle);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));

        JButton btnPatients = createSidebarButton("📋 Gestion des Patients");
        btnPatients.addActionListener(e -> {
            try {
                showPanel(new PatientPanel());
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });
        sidebar.add(btnPatients);

        JButton btnRdv = createSidebarButton("📅 Rendez-vous");
        btnRdv.addActionListener(e -> {
            showPanel(new RendezVousPanel());
        });
        sidebar.add(btnRdv);

        JButton btnFactures = createSidebarButton("💰 Factures");
        btnFactures.addActionListener(e -> {
            showPanel(new FacturePanel());
        });
        sidebar.add(btnFactures);

// --- Antécédents ---
        JButton btnAntecedent = createSidebarButton("🩺 Gérer antécédents");
        btnAntecedent.addActionListener(e -> {
            showPanel(new AntecedentPanel());
        });
        sidebar.add(btnAntecedent);

// --- Dossier Médical ---
        JButton btnDossier = createSidebarButton(" Gérer Dossier médical");
        btnDossier.addActionListener(e -> {
            showPanel(new DossierMedicalPanel());
        });
        sidebar.add(btnDossier);

// --- Situation Financière ---
        JButton btnSituation = createSidebarButton(" Gérer Situation financière");
        btnSituation.addActionListener(e -> {
            showPanel(new SituationFinancierePanel());
        });
        sidebar.add(btnSituation);

        sidebar.add(Box.createRigidArea(new Dimension(0, 25)));
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(52, 73, 94));
        sidebar.add(separator);
        sidebar.add(Box.createRigidArea(new Dimension(0, 25)));

        return sidebar;
    }

    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 40));
        button.setMinimumSize(new Dimension(220, 40));
        button.setBackground(BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(60, 80, 100));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_COLOR);
            }
        });
        return button;
    }

    /** Contenu par défaut (cartes sur background) */
    private void loadDefaultContent() {
        contentPanel.removeAll();

        // Panel principal sur le background
        JPanel mainContentContainer = new JPanel();
        mainContentContainer.setOpaque(false); // Transparence pour voir le fond
        mainContentContainer.setLayout(new BoxLayout(mainContentContainer, BoxLayout.Y_AXIS));
        mainContentContainer.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // --- Message Bienvenue ---
        JLabel welcomeLabel = new JLabel("Bienvenue sur le Dashboard Secrétaire");
        welcomeLabel.setFont(new Font("Arial Black", Font.BOLD, 28));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Centré horizontalement
        mainContentContainer.add(welcomeLabel);
        mainContentContainer.add(Box.createRigidArea(new Dimension(0, 40))); // Espace sous le texte

        // Panel vertical pour cartes
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setOpaque(false);

        // Carte RDV
        JPanel rdvCard = new JPanel(new BorderLayout());
        rdvCard.setBackground(new Color(52, 152, 219));
        rdvCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        rdvCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120)); // Hauteur fixe, largeur flexible
        JLabel rdvTitle = new JLabel("Rendez-vous aujourd'hui", SwingConstants.CENTER);
        rdvTitle.setForeground(Color.WHITE);
        rdvTitle.setFont(new Font("Arial", Font.PLAIN, 16));

        int rdvTodayCount = 0;
        try {
            rdvTodayCount = new RendezvousRepositoryImpl().getRdvToday().size();
        } catch (Exception e) {}

        JLabel rdvCount = new JLabel(String.valueOf(rdvTodayCount), SwingConstants.CENTER);
        rdvCount.setForeground(Color.WHITE);
        rdvCount.setFont(new Font("Arial Black", Font.BOLD, 36));

        rdvCard.add(rdvTitle, BorderLayout.NORTH);
        rdvCard.add(rdvCount, BorderLayout.CENTER);
        statsPanel.add(rdvCard);
        statsPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Espace entre cartes

        // Carte Factures
        JPanel factCard = new JPanel(new BorderLayout());
        factCard.setBackground(new Color(155, 89, 182));
        factCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        factCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        JLabel factTitle = new JLabel("Factures non payées", SwingConstants.CENTER);
        factTitle.setForeground(Color.WHITE);
        factTitle.setFont(new Font("Arial", Font.PLAIN, 16));

        int unpaidCount = 0;
        try {
            unpaidCount = new FactureRepository().getFacturesNonPayees().size();
        } catch (Exception e) {}

        JLabel factCount = new JLabel(String.valueOf(unpaidCount), SwingConstants.CENTER);
        factCount.setForeground(Color.WHITE);
        factCount.setFont(new Font("Arial Black", Font.BOLD, 36));

        factCard.add(factTitle, BorderLayout.NORTH);
        factCard.add(factCount, BorderLayout.CENTER);
        statsPanel.add(factCard);

        // Ajouter panel cartes au main container
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT); // Centrer horizontalement
        mainContentContainer.add(statsPanel);




        // Ajouter le main container centré
        contentPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        contentPanel.add(mainContentContainer, gbc);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /** Frame générique pour autres pages */
    private void loadGenericFrame(String pageName) {
        contentPanel.removeAll();
        JLabel pageLabel = new JLabel(
                "<html><h1 style='color: #2980b9;'>Page : " + pageName + " chargée.</h1>" +
                        "<p>Ceci est l'espace où le contenu sera affiché.</p></html>",
                SwingConstants.CENTER);
        contentPanel.add(pageLabel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /** Panel avec image de fond */
    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            try {
                ImageIcon icon = new ImageIcon(imagePath);
                backgroundImage = icon.getImage();
            } catch (Exception e) {
                System.out.println("Image non trouvée: " + e.getMessage());
            }
            setLayout(new BorderLayout());
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }
    private void showPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingDashboard());
    }
}
