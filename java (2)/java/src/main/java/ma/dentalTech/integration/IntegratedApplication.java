package ma.dentalTech.integration;

import ma.dentalTech.configuration.DatabaseConfig;

import cabinetMedical.mvc.controllers.CabinetMedicaleController;
import cabinetMedical.mvc.controllers.ChargeController;
import cabinetMedical.mvc.controllers.RevenueController;
import cabinetMedical.mvc.controllers.StatistiqueController;
import cabinetMedical.service.api.CabinetMedicaleService;
import cabinetMedical.service.api.ChargeService;
import cabinetMedical.service.api.RevenueService;
import cabinetMedical.service.api.StatistiqueService;
import cabinetMedical.service.impl.CabinetMedicaleServiceImpl;
import cabinetMedical.service.impl.ChargeServiceImpl;
import cabinetMedical.service.impl.RevenueServiceImpl;
import cabinetMedical.service.impl.StatistiqueServiceImpl;
import cabinetMedical.mvc.ui.CabinetMedicalMainPanel;

import ma.dentalTech.configuration.DatabaseConfig;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Classe d'intégration principale pour tous les modules
 * DentalTech + CabinetMedical
 */
public class IntegratedApplication extends JFrame {
    
    // Controllers pour tous les modules
    private CabinetMedicaleController cabinetController;
    private ChargeController chargeController;
    private RevenueController revenueController;
    private StatistiqueController statistiqueController;
    
    public IntegratedApplication() {
        initializeServices();
        initializeUI();
        testConnections();
    }
    
    private void initializeServices() {
        try {
            // Initialiser les services CabinetMedical
            CabinetMedicaleService cabinetService = new CabinetMedicaleServiceImpl();
            ChargeService chargeService = new ChargeServiceImpl();
            RevenueService revenueService = new RevenueServiceImpl();
            StatistiqueService statistiqueService = new StatistiqueServiceImpl();
            
            // Initialiser les controllers
            cabinetController = new CabinetMedicaleController(cabinetService);
            chargeController = new ChargeController(chargeService);
            revenueController = new RevenueController(revenueService);
            statistiqueController = new StatistiqueController(statistiqueService);
            
            System.out.println("✅ Services CabinetMedical initialisés avec succès");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'initialisation des services: " + e.getMessage());
        }
    }
    
    private void initializeUI() {
        setTitle("DentalTech + CabinetMedical - Application Intégrée");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 700));
        
        // Créer le panel principal avec onglets
        CabinetMedicalMainPanel cabinetPanel = new CabinetMedicalMainPanel(
            cabinetController, chargeController, revenueController, statistiqueController,
            null, null, null, null // Services déjà initialisés
        );
        
        // Créer un onglet pour la configuration
        JPanel configPanel = createConfigurationPanel();
        
        // Ajouter les onglets
        JTabbedPane mainTabbedPane = new JTabbedPane();
        mainTabbedPane.addTab("Gestion CabinetMedical", null, cabinetPanel);
        mainTabbedPane.addTab("Configuration", null, configPanel);
        
        setContentPane(mainTabbedPane);
        
        // Menu bar
        createMenuBar();
    }
    
    private JPanel createConfigurationPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Panel d'information
        JPanel infoPanel = new JPanel(new GridLayout(0, 1));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Informations Système"));
        
        JLabel infoLabel = new JLabel("<html><b>Application Intégrée</b><br>" +
            "Modules: DentalTech + CabinetMedical<br>" +
            "Base de données: rendmedical<br>" +
            "Architecture: MVC + JDBC</html>");
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(infoLabel);
        
        // Panel de test
        JPanel testPanel = new JPanel(new FlowLayout());
        testPanel.setBorder(BorderFactory.createTitledBorder("Tests"));
        
        JButton testConnBtn = new JButton("Tester les connexions");
        testConnBtn.addActionListener(e -> testConnections());
        
        JButton displayConfigBtn = new JButton("Afficher la configuration");
        displayConfigBtn.addActionListener(e -> DatabaseConfig.displayConfiguration());
        
        testPanel.add(testConnBtn);
        testPanel.add(displayConfigBtn);
        
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(testPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // Menu Fichier
        JMenu fileMenu = new JMenu("Fichier");
        JMenuItem exitItem = new JMenuItem("Quitter");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        // Menu Modules
        JMenu modulesMenu = new JMenu("Modules");
        JMenuItem cabinetItem = new JMenuItem("Rafraîchir CabinetMedical");
        cabinetItem.addActionListener(e -> refreshCabinetMedical());
        modulesMenu.add(cabinetItem);
        
        // Menu Aide
        JMenu helpMenu = new JMenu("Aide");
        JMenuItem aboutItem = new JMenuItem("À propos");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(modulesMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void testConnections() {
        boolean allOk = DatabaseConfig.testAllConnections();
        if (allOk) {
            JOptionPane.showMessageDialog(this, 
                "✅ Toutes les connexions sont opérationnelles!", 
                "Test des Connexions", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, 
                "❌ Certaines connexions ont échoué!\nVérifiez la configuration.", 
                "Erreur de Connexion", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshCabinetMedical() {
        JOptionPane.showMessageDialog(this, 
            "🔄 Module CabinetMedical rafraîchi!", 
            "Rafraîchissement", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showAbout() {
        JOptionPane.showMessageDialog(this, 
            "<html><b>DentalTech + CabinetMedical</b><br><br>" +
            "Version: 2.0<br>" +
            "Architecture: MVC + JDBC<br>" +
            "Modules: Gestion Dentaire + Gestion Financière<br>" +
            "Base de données: MySQL<br>" +
            "Auteur: Cabinet Médical Team</html>", 
            "À propos", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        // Définir le look and feel système
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Afficher la configuration au démarrage
        DatabaseConfig.displayConfiguration();
        
        // Lancer l'application
        SwingUtilities.invokeLater(() -> {
            IntegratedApplication app = new IntegratedApplication();
            app.setVisible(true);
        });
    }
}
