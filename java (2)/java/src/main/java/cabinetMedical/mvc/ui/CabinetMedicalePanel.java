package cabinetMedical.mvc.ui;

import cabinetMedical.mvc.controllers.CabinetMedicaleController;
import cabinetMedical.mvc.dto.CabinetMedicaleDTO;
import cabinetMedical.service.api.CabinetMedicaleService;
import cabinetMedical.entities.CabinetMedicale;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.text.SimpleDateFormat;

public class CabinetMedicalePanel extends JPanel {
    
    private final CabinetMedicaleController cabinetController;
    private final CabinetMedicaleService cabinetService;
    
    // Components
    private JTable cabinetTable;
    private DefaultTableModel tableModel;
    private JTextField nomField;
    private JTextField adresseField;
    private JTextField telephoneField;
    private JTextField emailField;
    private JSpinner heureOuvertureSpinner;
    private JSpinner heureFermetureSpinner;
    private JSpinner capaciteSpinner;
    private JTextField specialiteField;
    private JCheckBox actifCheckBox;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton refreshButton;
    
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    
    public CabinetMedicalePanel(CabinetMedicaleController cabinetController, CabinetMedicaleService cabinetService) {
        this.cabinetController = cabinetController;
        this.cabinetService = cabinetService;
        initializeComponents();
        layoutComponents();
        loadCabinets();
    }
    
    private void initializeComponents() {
        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Adresse", "Téléphone", "Email", 
                                               "Ouverture", "Fermeture", "Capacité", "Spécialité", "Actif"}, 0);
        cabinetTable = new JTable(tableModel);
        
        // Form fields
        nomField = new JTextField(20);
        adresseField = new JTextField(30);
        telephoneField = new JTextField(20);
        emailField = new JTextField(30);
        
        // Spinners
        SpinnerDateModel ouvertureModel = new SpinnerDateModel();
        SpinnerDateModel fermetureModel = new SpinnerDateModel();
        heureOuvertureSpinner = new JSpinner(ouvertureModel);
        heureFermetureSpinner = new JSpinner(fermetureModel);
        
        capaciteSpinner = new JSpinner(new SpinnerNumberModel(50, 1, 1000, 1));
        specialiteField = new JTextField(20);
        actifCheckBox = new JCheckBox("Actif");
        actifCheckBox.setSelected(true);
        
        // Buttons
        addButton = new JButton("Ajouter");
        updateButton = new JButton("Modifier");
        deleteButton = new JButton("Supprimer");
        refreshButton = new JButton("Rafraîchir");
        
        // Configure spinners for time only
        JSpinner.DateEditor ouvertureEditor = new JSpinner.DateEditor(heureOuvertureSpinner);
        ouvertureEditor.getFormat().applyPattern("HH:mm");
        JSpinner.DateEditor fermetureEditor = new JSpinner.DateEditor(heureFermetureSpinner);
        fermetureEditor.getFormat().applyPattern("HH:mm");
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nom:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        formPanel.add(nomField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Adresse:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        formPanel.add(adresseField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Téléphone:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        formPanel.add(telephoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Ouverture:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        formPanel.add(heureOuvertureSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Fermeture:"), gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        formPanel.add(heureFermetureSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Capacité:"), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        formPanel.add(capaciteSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("Spécialité:"), gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        formPanel.add(specialiteField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(actifCheckBox, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(buttonPanel, gbc);
        
        // Add panels to main panel
        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(cabinetTable), BorderLayout.CENTER);
        
        // Event listeners
        setupEventListeners();
    }
    
    private void setupEventListeners() {
        addButton.addActionListener(e -> addCabinet());
        updateButton.addActionListener(e -> updateCabinet());
        deleteButton.addActionListener(e -> deleteCabinet());
        refreshButton.addActionListener(e -> loadCabinets());
        
        // Table selection listener
        cabinetTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = cabinetTable.getSelectedRow();
                if (selectedRow >= 0) {
                    populateFormFromTable(selectedRow);
                }
            }
        });
    }
    
    private void addCabinet() {
        try {
            CabinetMedicale cabinet = new CabinetMedicale();
            cabinet.setNom(nomField.getText());
            cabinet.setAdresse(adresseField.getText());
            cabinet.setTelephone(telephoneField.getText());
            cabinet.setEmail(emailField.getText());
            
            // Convertir les valeurs des spinners en LocalTime
            java.sql.Date ouvertureDate = (java.sql.Date) heureOuvertureSpinner.getValue();
            java.sql.Date fermetureDate = (java.sql.Date) heureFermetureSpinner.getValue();
            
            if (ouvertureDate != null) {
                cabinet.setHeureOuverture(new java.sql.Time(ouvertureDate.getTime()).toLocalTime());
            }
            if (fermetureDate != null) {
                cabinet.setHeureFermeture(new java.sql.Time(fermetureDate.getTime()).toLocalTime());
            }
            
            cabinet.setCapacitePatients((Integer) capaciteSpinner.getValue());
            cabinet.setSpecialite(specialiteField.getText());
            cabinet.setActif(actifCheckBox.isSelected());
            
            CabinetMedicale savedCabinet = cabinetController.createCabinet(cabinet);
            if (savedCabinet != null) {
                JOptionPane.showMessageDialog(this, "Cabinet ajouté avec succès!");
                clearForm();
                loadCabinets();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout du cabinet: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateCabinet() {
        try {
            int selectedRow = cabinetTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                CabinetMedicale cabinet = cabinetController.findCabinetById(id);
                
                if (cabinet != null) {
                    cabinet.setNom(nomField.getText());
                    cabinet.setAdresse(adresseField.getText());
                    cabinet.setTelephone(telephoneField.getText());
                    cabinet.setEmail(emailField.getText());
                    
                    // Convertir les valeurs des spinners en LocalTime
                    java.sql.Date ouvertureDate = (java.sql.Date) heureOuvertureSpinner.getValue();
                    java.sql.Date fermetureDate = (java.sql.Date) heureFermetureSpinner.getValue();
                    
                    if (ouvertureDate != null) {
                        cabinet.setHeureOuverture(new java.sql.Time(ouvertureDate.getTime()).toLocalTime());
                    }
                    if (fermetureDate != null) {
                        cabinet.setHeureFermeture(new java.sql.Time(fermetureDate.getTime()).toLocalTime());
                    }
                    
                    cabinet.setCapacitePatients((Integer) capaciteSpinner.getValue());
                    cabinet.setSpecialite(specialiteField.getText());
                    cabinet.setActif(actifCheckBox.isSelected());
                    
                    CabinetMedicale updatedCabinet = cabinetController.updateCabinet(cabinet);
                    if (updatedCabinet != null) {
                        JOptionPane.showMessageDialog(this, "Cabinet modifié avec succès!");
                        loadCabinets();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la modification du cabinet: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteCabinet() {
        try {
            int selectedRow = cabinetTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Voulez-vous vraiment supprimer ce cabinet?", 
                    "Confirmation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (cabinetController.deleteCabinet(id)) {
                        JOptionPane.showMessageDialog(this, "Cabinet supprimé avec succès!");
                        loadCabinets();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression du cabinet: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadCabinets() {
        try {
            List<CabinetMedicale> cabinets = cabinetController.getAllCabinets();
            tableModel.setRowCount(0);
            
            for (CabinetMedicale cabinet : cabinets) {
                Object[] row = {
                    cabinet.getIdCabinet(),
                    cabinet.getNom(),
                    cabinet.getAdresse(),
                    cabinet.getTelephone(),
                    cabinet.getEmail(),
                    cabinet.getHeureOuverture() != null ? cabinet.getHeureOuverture().format(TIME_FORMATTER) : "",
                    cabinet.getHeureFermeture() != null ? cabinet.getHeureFermeture().format(TIME_FORMATTER) : "",
                    cabinet.getCapacitePatients(),
                    cabinet.getSpecialite(),
                    cabinet.getActif()
                };
                tableModel.addRow(row);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des cabinets: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void populateFormFromTable(int row) {
        nomField.setText((String) tableModel.getValueAt(row, 1));
        adresseField.setText((String) tableModel.getValueAt(row, 2));
        telephoneField.setText((String) tableModel.getValueAt(row, 3));
        emailField.setText((String) tableModel.getValueAt(row, 4));
        
        String ouvertureStr = (String) tableModel.getValueAt(row, 5);
        String fermetureStr = (String) tableModel.getValueAt(row, 6);
        
        // Pour les spinners de temps, nous devons convertir en java.util.Date
        try {
            if (!ouvertureStr.isEmpty()) {
                LocalTime ouverture = LocalTime.parse(ouvertureStr, TIME_FORMATTER);
                java.util.Date ouvertureDate = new java.util.Date();
                ouvertureDate.setHours(ouverture.getHour());
                ouvertureDate.setMinutes(ouverture.getMinute());
                ouvertureDate.setSeconds(0);
                heureOuvertureSpinner.setValue(ouvertureDate);
            }
            
            if (!fermetureStr.isEmpty()) {
                LocalTime fermeture = LocalTime.parse(fermetureStr, TIME_FORMATTER);
                java.util.Date fermetureDate = new java.util.Date();
                fermetureDate.setHours(fermeture.getHour());
                fermetureDate.setMinutes(fermeture.getMinute());
                fermetureDate.setSeconds(0);
                heureFermetureSpinner.setValue(fermetureDate);
            }
        } catch (Exception e) {
            // Ignorer les erreurs de conversion
        }
        
        capaciteSpinner.setValue(tableModel.getValueAt(row, 7));
        specialiteField.setText((String) tableModel.getValueAt(row, 8));
        actifCheckBox.setSelected((Boolean) tableModel.getValueAt(row, 9));
    }
    
    private void clearForm() {
        nomField.setText("");
        adresseField.setText("");
        telephoneField.setText("");
        emailField.setText("");
        // Valeurs par défaut pour les spinners
        heureOuvertureSpinner.setValue(new java.util.Date());
        heureFermetureSpinner.setValue(new java.util.Date());
        capaciteSpinner.setValue(50);
        specialiteField.setText("");
        actifCheckBox.setSelected(true);
    }
}
