package ma.mvc.ui;

import ma.cabinetDentaire.App;
import ma.dentalTech.mvc.ui.panel.*;
import ma.entities.classes.AgendaMensuel;
import ma.entities.classes.RDV;
import ma.entities.enums.Mois;
import ma.repository.AgendaMensuelRepository;
import ma.repository.RendezvousRepositoryImpl;
//import ma.utils.MainApp;
import ma.mvc.ui.AgendaMensuelPanel;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.ArrayList;

public class SwingDashboardmedecin extends JFrame {

    private JPanel contentPanel;

    private static final Color SIDEBAR_COLOR = new Color(44, 62, 80);
    private static final Color BUTTON_COLOR = new Color(52, 73, 94);
    private static final Color HEADER_COLOR = Color.WHITE;
    private static final String BACKGROUND_IMAGE_PATH = "C:\\Users\\Lenovo\\Downloads\\backinch.jpg";

    public SwingDashboardmedecin() {
        setTitle("Secrétariat Médical - Dashboard Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        contentPanel = new BackgroundPanel(BACKGROUND_IMAGE_PATH);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(contentPanel, BorderLayout.CENTER);

        loadDefaultContent();
        setJMenuBar(buildMenuBar());
        setVisible(true);
    }

    // ---------------- Header ----------------
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_COLOR);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        // Logo + texte
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        logoPanel.setBackground(HEADER_COLOR);
        ImageIcon logoIcon = new ImageIcon("C:\\Users\\Lenovo\\Downloads\\logoinch.jpg.jpeg");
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

        // User info
        JPanel userInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        userInfo.setBackground(HEADER_COLOR);
        ImageIcon avatarIcon = new ImageIcon("C:\\Users\\Lenovo\\Downloads\\medi.png");
        Image avatarImg = avatarIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        avatarIcon = new ImageIcon(avatarImg);
        JLabel userPhoto = new JLabel(avatarIcon);
        JLabel userName = new JLabel("Medecin M. ROUDANI");
        userName.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnNotif = new JButton("🔔");
        btnNotif.setFont(new Font("Arial", Font.BOLD, 14));
        btnNotif.setFocusPainted(false);
        btnNotif.setBackground(new Color(52, 152, 219));
        btnNotif.setForeground(Color.WHITE);
        btnNotif.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Vous avez 3 notifications !", "Notifications", JOptionPane.INFORMATION_MESSAGE));




        userInfo.add(userName);
        userInfo.add(userPhoto);
        userInfo.add(btnNotif);
        header.add(userInfo, BorderLayout.EAST);
        header.setPreferredSize(new Dimension(800, 60));

        return header;
    }

    // ---------------- Sidebar ----------------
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

        // Agenda
        JButton btnAgenda = createSidebarButton(" Mon Agenda");
        btnAgenda.addActionListener(e -> showPanel(new AgendaMensuelPanel()));
        sidebar.add(btnAgenda);

        // RDV
        JButton btnRdv = createSidebarButton(" Rendez-vous");
        btnRdv.addActionListener(e -> showPanel(new RendezVousMedecinPanel()));
        sidebar.add(btnRdv);

        // Certificat
        JButton btnCertif = createSidebarButton(" Gérer certificat");
        btnCertif.addActionListener(e -> showPanel(new CertificatPanel()));
        sidebar.add(btnCertif);

        // Consultation
        JButton btnConsult = createSidebarButton(" Gérer Consultation");
        btnConsult.addActionListener(e -> showPanel(new ConsultationPanel()));
        sidebar.add(btnConsult);

        // Intervention
        JButton btnInter = createSidebarButton(" Gérer Intervention");
        btnInter.addActionListener(e -> showPanel(new InterventionMedecinPanel()));
        sidebar.add(btnInter);

        // Patient
        JButton btnPatient = createSidebarButton(" Gérer Patient");
        btnPatient.addActionListener(e -> {
            try {
                showPanel(new PatientPanel());
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        sidebar.add(btnPatient);

        // Ordonnance
        JButton btnOrd = createSidebarButton(" Gérer Ordonnance");
        btnOrd.addActionListener(e -> showPanel(new OrdonnancePanel()));
        sidebar.add(btnOrd);

        // Prescription
        JButton btnPres = createSidebarButton(" Gérer Prescription");
        btnPres.addActionListener(e -> showPanel(new PrescriptionPanel()));
        sidebar.add(btnPres);
        JButton btnActe = createSidebarButton(" Gérer Actes");
        btnActe.addActionListener(e -> showPanel(new ActePanel()));
        sidebar.add(btnActe);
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
        sidebar.add(new JSeparator());
        sidebar.add(Box.createRigidArea(new Dimension(0, 25)));

        return sidebar;
    }


    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 40));
        button.setBackground(BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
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

    // ---------------- Contenu ----------------
    private void loadDefaultContent() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());

        JPanel mainContent = new JPanel();
        mainContent.setOpaque(false);
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel welcomeLabel = new JLabel("Bienvenue sur le Dashboard du Médecin", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial Black", Font.BOLD, 28));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainContent.add(welcomeLabel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));

        // -------- Rendez-vous --------
        JPanel rdvCard = new JPanel(new BorderLayout());
        rdvCard.setBackground(new Color(52, 152, 219));
        rdvCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel rdvTitle = new JLabel("Rendez-vous Aujourd'hui", SwingConstants.CENTER);
        rdvTitle.setForeground(Color.WHITE);
        rdvTitle.setFont(new Font("Arial", Font.BOLD, 16));
        rdvCard.add(rdvTitle, BorderLayout.NORTH);

        List<RDV> rdvTodayList = new ArrayList<>();
        try {
            rdvTodayList = new RendezvousRepositoryImpl().getRdvTodayFull();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[] columnNames = {"ID", "Patient", "Médecin", "Date", "Heure", "Motif", "Note", "Statut"};
        Object[][] data = new Object[rdvTodayList.size()][columnNames.length];

        for (int i = 0; i < rdvTodayList.size(); i++) {
            RDV rdv = rdvTodayList.get(i);
            data[i][0] = rdv.getIdRDV();
            data[i][1] = rdv.getPatient().getIdPatient();
            data[i][2] = rdv.getMedecin().getIdMedecin();
            data[i][3] = rdv.getDateRdv();
            data[i][4] = rdv.getHeure();
            data[i][5] = rdv.getMotif();
            data[i][6] = rdv.getNoteMedecin();
            data[i][7] = rdv.getStatut();
        }

        JTable rdvTable = new JTable(data, columnNames);
        rdvTable.setFillsViewportHeight(true);
        rdvTable.setRowHeight(25);
        JScrollPane rdvScroll = new JScrollPane(rdvTable);
        rdvCard.add(rdvScroll, BorderLayout.CENTER);
        mainContent.add(rdvCard);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));

        // -------- Agenda Mensuel --------
        JPanel agendaCard = new JPanel();
        agendaCard.setBackground(new Color(155, 89, 182));
        agendaCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        agendaCard.setLayout(new BorderLayout());

        JLabel agendaTitle = new JLabel("Agenda Mensuel", SwingConstants.CENTER);
        agendaTitle.setForeground(Color.WHITE);
        agendaTitle.setFont(new Font("Arial", Font.BOLD, 16));
        agendaCard.add(agendaTitle, BorderLayout.NORTH);

        // Calendar panel
        JPanel calendarPanel = new JPanel(new GridLayout(0, 7)); // 7 colonnes = jours de la semaine
        calendarPanel.setBackground(Color.WHITE);

        String[] days = {"Lun", "Mar", "Mer", "Jeu", "Ven", "Sam", "Dim"};
        for (String d : days) {
            JLabel lbl = new JLabel(d, SwingConstants.CENTER);
            lbl.setFont(new Font("Arial", Font.BOLD, 12));
            lbl.setForeground(Color.BLACK);
            calendarPanel.add(lbl);
        }

        // Obtenir le mois courant
        LocalDate today = LocalDate.now();
        YearMonth yearMonth = YearMonth.of(today.getYear(), today.getMonthValue());
        int daysInMonth = yearMonth.lengthOfMonth();
        int firstDayOfWeek = LocalDate.of(today.getYear(), today.getMonthValue(), 1).getDayOfWeek().getValue(); // 1=Lundi

        // Jours indisponibles
        List<Integer> joursIndispo = new ArrayList<>();
        try {
            List<AgendaMensuel> agendaList = new AgendaMensuelRepository().findAll();
            for (AgendaMensuel ag : agendaList) {
                if (ag.getMois() == Mois.values()[today.getMonthValue() - 1]) {
                    joursIndispo = ag.getJoursNonDisponible();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Ajouter cases vides avant le premier jour
        for (int i = 1; i < firstDayOfWeek; i++) {
            calendarPanel.add(new JLabel(""));
        }

        // Ajouter jours du mois
        for (int day = 1; day <= daysInMonth; day++) {
            JLabel lbl = new JLabel(String.valueOf(day), SwingConstants.CENTER);
            if (joursIndispo.contains(day)) {
                lbl.setForeground(Color.RED); // jours non disponibles en rouge
            } else {
                lbl.setForeground(Color.BLACK);
            }
            lbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            calendarPanel.add(lbl);
        }

        JScrollPane agendaScroll = new JScrollPane(calendarPanel);
        agendaScroll.setPreferredSize(new Dimension(900, 250));
        agendaCard.add(agendaScroll, BorderLayout.CENTER);

        mainContent.add(agendaCard);

        contentPanel.add(mainContent, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ---------------- Background Panel ----------------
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
        SwingUtilities.invokeLater(() -> new SwingDashboardmedecin());
    }
}
