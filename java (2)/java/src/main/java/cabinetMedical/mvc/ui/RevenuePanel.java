package cabinetMedical.mvc.ui;

import cabinetMedical.mvc.controllers.RevenueController;
import cabinetMedical.mvc.dto.RevenueDTO;
import cabinetMedical.service.api.RevenueService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RevenuePanel extends JPanel {
    
    private final RevenueController revenueController;
    private final RevenueService revenueService;
    
    // Components
    private JTable revenueTable;
    private DefaultTableModel tableModel;
    private JTextField libelleField;
    private JTextArea descriptionArea;
    private JTextField montantField;
    private JTextField dateField;
    private JComboBox<String> typeRevenueCombo;
    private JComboBox<String> sourceCombo;
    private JComboBox<Long> cabinetCombo;
    private JCheckBox payeCheckBox;
    private JTextField datePaiementField;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton markPaidButton;
    private JButton refreshButton;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public RevenuePanel(RevenueController revenueController, RevenueService revenueService) {
        this.revenueController = revenueController;
        this.revenueService = revenueService;
        initializeComponents();
        layoutComponents();
        loadRevenues();
    }
    
    private void initializeComponents() {
        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Libellé", "Description", "Montant", 
                                               "Date", "Type", "Source", "Patient", 
                                               "Facture", "Cabinet", "Payé", "Paiement"}, 0);
        revenueTable = new JTable(tableModel);
        
        // Form fields
        libelleField = new JTextField(20);
        descriptionArea = new JTextArea(3, 5);
        montantField = new JTextField(15);
        dateField = new JTextField(15);
        
        typeRevenueCombo = new JComboBox<>(new String[]{"CONSULTATION", "ACTE", "PRODUIT", "AUTRE"});
        sourceCombo = new JComboBox<>(new String[]{"PATIENT", "ASSURANCE", "AUTRE"});
        cabinetCombo = new JComboBox<>();
        payeCheckBox = new JCheckBox("Payé");
        datePaiementField = new JTextField(15);
        
        // Buttons
        addButton = new JButton("Ajouter");
        updateButton = new JButton("Modifier");
        deleteButton = new JButton("Supprimer");
        markPaidButton = new JButton("Marquer comme payé");
        refreshButton = new JButton("Rafraîchir");
        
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
        formPanel.add(new JLabel("Libellé:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2;
        formPanel.add(libelleField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2;
        formPanel.add(new JScrollPane(descriptionArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Montant:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        formPanel.add(montantField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Date:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(dateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        formPanel.add(typeRevenueCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Source:"), gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        formPanel.add(sourceCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Cabinet:"), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        formPanel.add(cabinetCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("Payé:"), gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        formPanel.add(payeCheckBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 8;
        formPanel.add(new JLabel("Date Paiement:"), gbc);
        gbc.gridx = 1; gbc.gridy = 8;
        formPanel.add(datePaiementField, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(markPaidButton);
        buttonPanel.add(refreshButton);
        
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(buttonPanel, gbc);
        
        // Add panels to main panel
        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(revenueTable), BorderLayout.CENTER);
    }
    
    private void setupEventListeners() {
        addButton.addActionListener(e -> addRevenue());
        updateButton.addActionListener(e -> updateRevenue());
        deleteButton.addActionListener(e -> deleteRevenue());
        markPaidButton.addActionListener(e -> markAsPaid());
        refreshButton.addActionListener(e -> loadRevenues());
        
        // Table selection listener
        revenueTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = revenueTable.getSelectedRow();
                if (selectedRow >= 0) {
                    populateFormFromTable(selectedRow);
                }
            }
        });
    }
    
    private void addRevenue() {
        try {
            cabinetMedical.entities.Revenue revenue = new cabinetMedical.entities.Revenue();
            revenue.setLibelle(libelleField.getText());
            revenue.setDescription(descriptionArea.getText());
            revenue.setMontant(new BigDecimal(montantField.getText()));
            revenue.setDateRevenue(LocalDate.parse(dateField.getText(), DATE_FORMATTER));
            revenue.setTypeRevenue((String) typeRevenueCombo.getSelectedItem());
            revenue.setSource((String) sourceCombo.getSelectedItem());
            revenue.setPaye(payeCheckBox.isSelected());
            
            Long idCabinet = (Long) cabinetCombo.getSelectedItem();
            if (idCabinet != null) {
                revenue.setIdCabinet(idCabinet);
            }
            
            if (!datePaiementField.getText().isEmpty()) {
                revenue.setDatePaiement(LocalDate.parse(datePaiementField.getText(), DATE_FORMATTER));
            }
            
            cabinetMedical.entities.Revenue savedRevenue = revenueController.createRevenue(revenue);
            if (savedRevenue != null) {
                JOptionPane.showMessageDialog(this, "Revenu ajouté avec succès!");
                clearForm();
                loadRevenues();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout du revenu: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateRevenue() {
        try {
            int selectedRow = revenueTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                cabinetMedical.entities.Revenue revenue = revenueController.findRevenueById(id);
                
                if (revenue != null) {
                    revenue.setLibelle(libelleField.getText());
                    revenue.setDescription(descriptionArea.getText());
                    revenue.setMontant(new BigDecimal(montantField.getText()));
                    revenue.setDateRevenue(LocalDate.parse(dateField.getText(), DATE_FORMATTER));
                    revenue.setTypeRevenue((String) typeRevenueCombo.getSelectedItem());
                    revenue.setSource((String) sourceCombo.getSelectedItem());
                    revenue.setPaye(payeCheckBox.isSelected());
                    
                    Long idCabinet = (Long) cabinetCombo.getSelectedItem();
                    if (idCabinet != null) {
                        revenue.setIdCabinet(idCabinet);
                    }
                    
                    if (!datePaiementField.getText().isEmpty()) {
                        revenue.setDatePaiement(LocalDate.parse(datePaiementField.getText(), DATE_FORMATTER));
                    }
                    
                    cabinetMedical.entities.Revenue updatedRevenue = revenueController.updateRevenue(revenue);
                    if (updatedRevenue != null) {
                        JOptionPane.showMessageDialog(this, "Revenu modifié avec succès!");
                        loadRevenues();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la modification du revenu: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteRevenue() {
        try {
            int selectedRow = revenueTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Voulez-vous vraiment supprimer ce revenu?", 
                    "Confirmation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (revenueController.deleteRevenue(id)) {
                        JOptionPane.showMessageDialog(this, "Revenu supprimé avec succès!");
                        loadRevenues();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression du revenu: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void markAsPaid() {
        try {
            int selectedRow = revenueTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                if (!datePaiementField.getText().isEmpty()) {
                    cabinetMedical.entities.Revenue markedRevenue = revenueController.markRevenueAsPaid(id, 
                            LocalDate.parse(datePaiementField.getText(), DATE_FORMATTER));
                    if (markedRevenue != null) {
                        JOptionPane.showMessageDialog(this, "Revenu marqué comme payé avec succès!");
                        loadRevenues();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors du marquage du revenu: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadRevenues() {
        try {
            List<cabinetMedical.entities.Revenue> revenues = revenueController.getAllRevenues();
            tableModel.setRowCount(0);
            
            for (cabinetMedical.entities.Revenue revenue : revenues) {
                Object[] row = {
                    revenue.getIdRevenue(),
                    revenue.getLibelle(),
                    revenue.getDescription(),
                    revenue.getMontant(),
                    revenue.getDateRevenue().format(DATE_FORMATTER),
                    revenue.getTypeRevenue(),
                    revenue.getSource(),
                    revenue.getIdPatient(),
                    revenue.getIdFacture(),
                    revenue.getIdCabinet(),
                    revenue.getPaye(),
                    revenue.getDatePaiement() != null ? revenue.getDatePaiement().format(DATE_FORMATTER) : ""
                };
                tableModel.addRow(row);
            }
            
            // Mettre à jour la liste des cabinets
            updateCabinetCombo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des revenus: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void populateFormFromTable(int row) {
        libelleField.setText((String) tableModel.getValueAt(row, 1));
        descriptionArea.setText((String) tableModel.getValueAt(row, 2));
        montantField.setText(tableModel.getValueAt(row, 3).toString());
        dateField.setText((String) tableModel.getValueAt(row, 4));
        typeRevenueCombo.setSelectedItem((String) tableModel.getValueAt(row, 5));
        sourceCombo.setSelectedItem((String) tableModel.getValueAt(row, 6));
        cabinetCombo.setSelectedItem(tableModel.getValueAt(row, 8));
        payeCheckBox.setSelected((Boolean) tableModel.getValueAt(row, 9));
        datePaiementField.setText((String) tableModel.getValueAt(row, 10));
    }
    
    private void updateCabinetCombo() {
        try {
            List<cabinetMedical.entities.CabinetMedicale> cabinets = revenueController.getAllCabinets();
            cabinetCombo.removeAllItems();
            
            for (cabinetMedical.entities.CabinetMedicale cabinet : cabinets) {
                cabinetCombo.addItem(cabinet.getIdCabinet());
            }
        } catch (Exception ex) {
            // Ignorer les erreurs
        }
    }
    
    private void clearForm() {
        libelleField.setText("");
        descriptionArea.setText("");
        montantField.setText("");
        dateField.setText("");
        typeRevenueCombo.setSelectedIndex(0);
        sourceCombo.setSelectedIndex(0);
        cabinetCombo.setSelectedIndex(0);
        payeCheckBox.setSelected(false);
        datePaiementField.setText("");
    }
}
