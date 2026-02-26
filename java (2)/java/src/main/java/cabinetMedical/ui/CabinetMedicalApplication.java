package cabinetMedical.ui;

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

import javax.swing.*;
import java.awt.*;

public class CabinetMedicalApplication extends JFrame {
    
    public CabinetMedicalApplication() {
        initializeServices();
        initializeUI();
    }
    
    private void initializeServices() {
        // Initialiser les services
        CabinetMedicaleService cabinetService = new CabinetMedicaleServiceImpl();
        ChargeService chargeService = new ChargeServiceImpl();
        RevenueService revenueService = new RevenueServiceImpl();
        StatistiqueService statistiqueService = new StatistiqueServiceImpl();
        
        // Initialiser les controllers
        CabinetMedicaleController cabinetController = new CabinetMedicaleController(cabinetService);
        ChargeController chargeController = new ChargeController(chargeService);
        RevenueController revenueController = new RevenueController(revenueService);
        StatistiqueController statistiqueController = new StatistiqueController(statistiqueService);
        
        // Créer le panel principal
        CabinetMedicalMainPanel mainPanel = new CabinetMedicalMainPanel(
            cabinetController, chargeController, revenueController, statistiqueController,
            cabinetService, chargeService, revenueService, statistiqueService
        );
        
        // Ajouter le panel à la fenêtre
        setContentPane(mainPanel);
    }
    
    private void initializeUI() {
        setTitle("Cabinet Médical - Gestion Financière");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(800, 600));
        
        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("Fichier");
        JMenuItem exitItem = new JMenuItem("Quitter");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("Aide");
        JMenuItem aboutItem = new JMenuItem("À propos");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this, 
            "Cabinet Médical - Module de Gestion Financière\nVersion 1.0", 
            "À propos", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }
    
    public static void main(String[] args) {
        // Définir le look and feel système
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Lancer l'application
        SwingUtilities.invokeLater(() -> {
            CabinetMedicalApplication app = new CabinetMedicalApplication();
            app.setVisible(true);
        });
    }
}
