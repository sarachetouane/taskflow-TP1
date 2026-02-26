package cabinetMedical.mvc.ui;

import cabinetMedical.mvc.controllers.CabinetMedicaleController;
import cabinetMedical.mvc.controllers.ChargeController;
import cabinetMedical.mvc.controllers.RevenueController;
import cabinetMedical.mvc.controllers.StatistiqueController;
import cabinetMedical.service.api.CabinetMedicaleService;
import cabinetMedical.service.api.ChargeService;
import cabinetMedical.service.api.RevenueService;
import cabinetMedical.service.api.StatistiqueService;

import javax.swing.*;
import java.awt.*;

public class CabinetMedicalMainPanel extends JTabbedPane {
    
    private final CabinetMedicaleController cabinetController;
    private final ChargeController chargeController;
    private final RevenueController revenueController;
    private final StatistiqueController statistiqueController;
    private final CabinetMedicaleService cabinetService;
    private final ChargeService chargeService;
    private final RevenueService revenueService;
    private final StatistiqueService statistiqueService;
    
    public CabinetMedicalMainPanel(CabinetMedicaleController cabinetController,
                               ChargeController chargeController,
                               RevenueController revenueController,
                               StatistiqueController statistiqueController,
                               CabinetMedicaleService cabinetService,
                               ChargeService chargeService,
                               RevenueService revenueService,
                               StatistiqueService statistiqueService) {
        this.cabinetController = cabinetController;
        this.chargeController = chargeController;
        this.revenueController = revenueController;
        this.statistiqueController = statistiqueController;
        this.cabinetService = cabinetService;
        this.chargeService = chargeService;
        this.revenueService = revenueService;
        this.statistiqueService = statistiqueService;
        
        initializeTabs();
    }
    
    private void initializeTabs() {
        // Onglet Cabinets
        CabinetMedicalePanel cabinetPanel = new CabinetMedicalePanel(cabinetController, cabinetService);
        addTab("Gestion des Cabinets", null, cabinetPanel);
        
        // Onglet Charges
        ChargePanel chargePanel = new ChargePanel(chargeController, chargeService);
        addTab("Gestion des Charges", null, chargePanel);
        
        // Onglet Revenus
        RevenuePanel revenuePanel = new RevenuePanel(revenueController, revenueService);
        addTab("Gestion des Revenus", null, revenuePanel);
        
        // Onglet Statistiques
        StatistiquePanel statistiquePanel = new StatistiquePanel(statistiqueController, statistiqueService);
        addTab("Statistiques", null, statistiquePanel);
        
        // Configuration des onglets
        setTabPlacement(JTabbedPane.TOP);
    }
}
