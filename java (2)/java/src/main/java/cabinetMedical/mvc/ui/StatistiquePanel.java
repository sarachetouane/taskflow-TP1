package cabinetMedical.mvc.ui;

import cabinetMedical.mvc.controllers.StatistiqueController;
import cabinetMedical.mvc.dto.StatistiqueDTO;
import cabinetMedical.service.api.StatistiqueService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class StatistiquePanel extends JPanel {
    
    private final StatistiqueController statistiqueController;
    private final StatistiqueService statistiqueService;
    
    // Components
    private JTable statistiqueTable;
    private DefaultTableModel tableModel;
    private JTextField periodeDebutField;
    private JTextField periodeFinField;
    private JComboBox<String> typePeriodeCombo;
    private JComboBox<Long> cabinetCombo;
    private JButton generateButton;
    private JButton refreshButton;
    private JPanel summaryPanel;
    private JLabel totalRevenuesLabel;
    private JLabel totalChargesLabel;
    private JLabel beneficeNetLabel;
    private JLabel nombrePatientsLabel;
    private JLabel nombreConsultationsLabel;
    private JLabel nombreActesLabel;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public StatistiquePanel(StatistiqueController statistiqueController, StatistiqueService statistiqueService) {
        this.statistiqueController = statistiqueController;
        this.statistiqueService = statistiqueService;
        initializeComponents();
        layoutComponents();
        loadStatistiques();
    }
    
    private void initializeComponents() {
        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Début", "Fin", "Type", 
                                               "Total Revenus", "Total Charges", "Bénéfice Net", 
                                               "Nb Patients", "Nb Consultations", "Nb Actes", "Cabinet"}, 0);
        statistiqueTable = new JTable(tableModel);
        
        // Form fields
        periodeDebutField = new JTextField(15);
        periodeFinField = new JTextField(15);
        typePeriodeCombo = new JComboBox<>(new String[]{"JOUR", "MOIS", "ANNEE"});
        cabinetCombo = new JComboBox<>();
        
        // Buttons
        generateButton = new JButton("Générer Statistiques");
        refreshButton = new JButton("Rafraîchir");
        
        // Summary panel
        summaryPanel = new JPanel(new GridLayout(0, 2, 5, 2));
        totalRevenuesLabel = new JLabel("Total Revenus: 0.00 €");
        totalChargesLabel = new JLabel("Total Charges: 0.00 €");
        beneficeNetLabel = new JLabel("Bénéfice Net: 0.00 €");
        nombrePatientsLabel = new JLabel("Nb Patients: 0");
        nombreConsultationsLabel = new JLabel("Nb Consultations: 0");
        nombreActesLabel = new JLabel("Nb Actes: 0");
        
        setupEventListeners();
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Début:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2;
        formPanel.add(periodeDebutField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Fin:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2;
        formPanel.add(periodeFinField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        formPanel.add(typePeriodeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Cabinet:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(cabinetCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(generateButton);
        buttonPanel.add(refreshButton);
        formPanel.add(buttonPanel, gbc);
        
        // Summary panel
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Résumé"));
        summaryPanel.add(totalRevenuesLabel);
        summaryPanel.add(totalChargesLabel);
        summaryPanel.add(beneficeNetLabel);
        summaryPanel.add(nombrePatientsLabel);
        summaryPanel.add(nombreConsultationsLabel);
        summaryPanel.add(nombreActesLabel);
        
        // Add panels to main panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(summaryPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(statistiqueTable), BorderLayout.CENTER);
    }
    
    private void setupEventListeners() {
        generateButton.addActionListener(e -> generateStatistiques());
        refreshButton.addActionListener(e -> loadStatistiques());
        
        // Table selection listener
        statistiqueTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = statistiqueTable.getSelectedRow();
                if (selectedRow >= 0) {
                    populateFormFromTable(selectedRow);
                }
            }
        });
    }
    
    private void generateStatistiques() {
        try {
            LocalDate debut = LocalDate.parse(periodeDebutField.getText(), DATE_FORMATTER);
            LocalDate fin = LocalDate.parse(periodeFinField.getText(), DATE_FORMATTER);
            String typePeriode = (String) typePeriodeCombo.getSelectedItem();
            Long idCabinet = (Long) cabinetCombo.getSelectedItem();
            
            cabinetMedical.entities.Statistique statistique;
            switch (typePeriode) {
                case "JOUR":
                    statistique = statistiqueController.generateDailyStatistiques(idCabinet, debut);
                    break;
                case "MOIS":
                    int year = debut.getYear();
                    int month = debut.getMonthValue();
                    statistique = statistiqueController.generateMonthlyStatistiques(idCabinet, year, month);
                    break;
                case "ANNEE":
                    int year2 = debut.getYear();
                    statistique = statistiqueController.generateYearlyStatistiques(idCabinet, year2);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Type de période non valide", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
            }
            
            if (statistique != null) {
                JOptionPane.showMessageDialog(this, "Statistiques générées avec succès!");
                loadStatistiques();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la génération des statistiques: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadStatistiques() {
        try {
            List<cabinetMedical.entities.Statistique> statistiques = statistiqueController.getAllStatistiques();
            tableModel.setRowCount(0);
            
            for (cabinetMedical.entities.Statistique stat : statistiques) {
                Object[] row = {
                    stat.getIdStatistique(),
                    stat.getPeriodeDebut().format(DATE_FORMATTER),
                    stat.getPeriodeFin().format(DATE_FORMATTER),
                    stat.getTypePeriode(),
                    stat.getTotalRevenues(),
                    stat.getTotalCharges(),
                    stat.getBeneficeNet(),
                    stat.getNombrePatients(),
                    stat.getNombreConsultations(),
                    stat.getNombreActes(),
                    stat.getIdCabinet()
                };
                tableModel.addRow(row);
            }
            
            updateSummary();
            updateCabinetCombo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des statistiques: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void populateFormFromTable(int row) {
        periodeDebutField.setText((String) tableModel.getValueAt(row, 1));
        periodeFinField.setText((String) tableModel.getValueAt(row, 2));
        typePeriodeCombo.setSelectedItem((String) tableModel.getValueAt(row, 3));
        cabinetCombo.setSelectedItem(tableModel.getValueAt(row, 8));
    }
    
    private void updateSummary() {
        try {
            BigDecimal totalRevenues = BigDecimal.ZERO;
            BigDecimal totalCharges = BigDecimal.ZERO;
            BigDecimal beneficeNet = BigDecimal.ZERO;
            int totalPatients = 0;
            int totalConsultations = 0;
            int totalActes = 0;
            
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                totalRevenues = totalRevenues.add((BigDecimal) tableModel.getValueAt(i, 3));
                totalCharges = totalCharges.add((BigDecimal) tableModel.getValueAt(i, 4));
                beneficeNet = beneficeNet.add((BigDecimal) tableModel.getValueAt(i, 5));
                totalPatients += (Integer) tableModel.getValueAt(i, 6);
                totalConsultations += (Integer) tableModel.getValueAt(i, 7);
                totalActes += (Integer) tableModel.getValueAt(i, 8);
            }
            
            totalRevenuesLabel.setText("Total Revenus: " + totalRevenues + " €");
            totalChargesLabel.setText("Total Charges: " + totalCharges + " €");
            beneficeNetLabel.setText("Bénéfice Net: " + beneficeNet + " €");
            nombrePatientsLabel.setText("Nb Patients: " + totalPatients);
            nombreConsultationsLabel.setText("Nb Consultations: " + totalConsultations);
            nombreActesLabel.setText("Nb Actes: " + totalActes);
            
            // Couleurs pour le bénéfice
            if (beneficeNet.compareTo(BigDecimal.ZERO) > 0) {
                beneficeNetLabel.setForeground(Color.GREEN.darker());
            } else if (beneficeNet.compareTo(BigDecimal.ZERO) < 0) {
                beneficeNetLabel.setForeground(Color.RED.darker());
            } else {
                beneficeNetLabel.setForeground(Color.BLACK);
            }
        } catch (Exception ex) {
            // Ignorer les erreurs
        }
    }
    
    private void updateCabinetCombo() {
        try {
            List<cabinetMedical.entities.CabinetMedicale> cabinets = statistiqueController.getAllCabinets();
            cabinetCombo.removeAllItems();
            
            for (cabinetMedical.entities.CabinetMedicale cabinet : cabinets) {
                cabinetCombo.addItem(cabinet.getIdCabinet());
            }
        } catch (Exception ex) {
            // Ignorer les erreurs
        }
    }
}
