package cabinetMedical.mvc.ui;

import cabinetMedical.mvc.controllers.ChargeController;
import cabinetMedical.mvc.dto.ChargeDTO;
import cabinetMedical.service.api.ChargeService;
import cabinetMedical.entities.Charge;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ChargePanel extends JPanel {
    
    private final ChargeController chargeController;
    private final ChargeService chargeService;
    
    // Components
    private JTable chargeTable;
    private DefaultTableModel tableModel;
    private JTextField libelleField;
    private JTextArea descriptionArea;
    private JTextField montantField;
    private JTextField dateField;
    private JComboBox<String> typeChargeCombo;
    private JComboBox<String> categorieCombo;
    private JCheckBox recurrentCheckBox;
    private JSpinner frequenceSpinner;
    private JComboBox<Long> cabinetCombo;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton refreshButton;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public ChargePanel(ChargeController chargeController, ChargeService chargeService) {
        this.chargeController = chargeController;
        this.chargeService = chargeService;
        initializeComponents();
        layoutComponents();
        loadCharges();
    }
    
    private void initializeComponents() {
        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Libellé", "Description", "Montant", 
                                               "Date", "Type", "Catégorie", "Récurrent", 
                                               "Fréquence", "Cabinet"}, 0);
        chargeTable = new JTable(tableModel);
        
        // Form fields
        libelleField = new JTextField(20);
        descriptionArea = new JTextArea(3, 5);
        montantField = new JTextField(15);
        dateField = new JTextField(15);
        
        typeChargeCombo = new JComboBox<>(new String[]{"SALAIRE", "LOYER", "MATERIEL", "AUTRE"});
        categorieCombo = new JComboBox<>(new String[]{"FIXE", "VARIABLE"});
        recurrentCheckBox = new JCheckBox("Récurrent");
        frequenceSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 12, 1));
        cabinetCombo = new JComboBox<>();
        
        // Buttons
        addButton = new JButton("Ajouter");
        updateButton = new JButton("Modifier");
        deleteButton = new JButton("Supprimer");
        refreshButton = new JButton("Rafraîchir");
        
        // Enable/disable frequence spinner based on recurrent checkbox
        recurrentCheckBox.addActionListener(e -> frequenceSpinner.setEnabled(recurrentCheckBox.isSelected()));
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
        formPanel.add(typeChargeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Catégorie:"), gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        formPanel.add(categorieCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Cabinet:"), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        formPanel.add(cabinetCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(recurrentCheckBox, gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        formPanel.add(new JLabel("Fréquence (mois):"), gbc);
        gbc.gridx = 2; gbc.gridy = 7;
        formPanel.add(frequenceSpinner, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(buttonPanel, gbc);
        
        // Add panels to main panel
        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(chargeTable), BorderLayout.CENTER);
        
        // Event listeners
        setupEventListeners();
    }
    
    private void setupEventListeners() {
        addButton.addActionListener(e -> addCharge());
        updateButton.addActionListener(e -> updateCharge());
        deleteButton.addActionListener(e -> deleteCharge());
        refreshButton.addActionListener(e -> loadCharges());
        
        // Table selection listener
        chargeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = chargeTable.getSelectedRow();
                if (selectedRow >= 0) {
                    populateFormFromTable(selectedRow);
                }
            }
        });
    }
    
    private void addCharge() {
        try {
            Charge charge = new Charge();
            charge.setLibelle(libelleField.getText());
            charge.setDescription(descriptionArea.getText());
            charge.setMontant(new BigDecimal(montantField.getText()));
            charge.setDateCharge(LocalDate.parse(dateField.getText(), DATE_FORMATTER));
            charge.setTypeCharge((String) typeChargeCombo.getSelectedItem());
            charge.setCategorie((String) categorieCombo.getSelectedItem());
            charge.setRecurrent(recurrentCheckBox.isSelected());
            charge.setFrequenceMois((Integer) frequenceSpinner.getValue());
            
            Long idCabinet = (Long) cabinetCombo.getSelectedItem();
            if (idCabinet != null) {
                charge.setIdCabinet(idCabinet);
            }
            
            Charge savedCharge = chargeController.createCharge(charge);
            if (savedCharge != null) {
                JOptionPane.showMessageDialog(this, "Charge ajoutée avec succès!");
                clearForm();
                loadCharges();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout de la charge: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateCharge() {
        try {
            int selectedRow = chargeTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                Charge charge = chargeController.findChargeById(id);
                
                if (charge != null) {
                    charge.setLibelle(libelleField.getText());
                    charge.setDescription(descriptionArea.getText());
                    charge.setMontant(new BigDecimal(montantField.getText()));
                    charge.setDateCharge(LocalDate.parse(dateField.getText(), DATE_FORMATTER));
                    charge.setTypeCharge((String) typeChargeCombo.getSelectedItem());
                    charge.setCategorie((String) categorieCombo.getSelectedItem());
                    charge.setRecurrent(recurrentCheckBox.isSelected());
                    charge.setFrequenceMois((Integer) frequenceSpinner.getValue());
                    
                    Long idCabinet = (Long) cabinetCombo.getSelectedItem();
                    if (idCabinet != null) {
                        charge.setIdCabinet(idCabinet);
                    }
                    
                    Charge updatedCharge = chargeController.updateCharge(charge);
                    if (updatedCharge != null) {
                        JOptionPane.showMessageDialog(this, "Charge modifiée avec succès!");
                        loadCharges();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la modification de la charge: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteCharge() {
        try {
            int selectedRow = chargeTable.getSelectedRow();
            if (selectedRow >= 0) {
                Long id = (Long) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Voulez-vous vraiment supprimer cette charge?", 
                    "Confirmation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (chargeController.deleteCharge(id)) {
                        JOptionPane.showMessageDialog(this, "Charge supprimée avec succès!");
                        loadCharges();
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression de la charge: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadCharges() {
        try {
            List<Charge> charges = chargeController.getAllCharges();
            tableModel.setRowCount(0);
            
            for (Charge charge : charges) {
                Object[] row = {
                    charge.getIdCharge(),
                    charge.getLibelle(),
                    charge.getDescription(),
                    charge.getMontant(),
                    charge.getDateCharge().format(DATE_FORMATTER),
                    charge.getTypeCharge(),
                    charge.getCategorie(),
                    charge.getRecurrent(),
                    charge.getFrequenceMois(),
                    charge.getIdCabinet()
                };
                tableModel.addRow(row);
            }
            
            // Mettre à jour la liste des cabinets
            updateCabinetCombo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des charges: " + ex.getMessage(), 
                                      "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void populateFormFromTable(int row) {
        libelleField.setText((String) tableModel.getValueAt(row, 1));
        descriptionArea.setText((String) tableModel.getValueAt(row, 2));
        montantField.setText(tableModel.getValueAt(row, 3).toString());
        dateField.setText((String) tableModel.getValueAt(row, 4));
        typeChargeCombo.setSelectedItem((String) tableModel.getValueAt(row, 5));
        categorieCombo.setSelectedItem((String) tableModel.getValueAt(row, 6));
        recurrentCheckBox.setSelected((Boolean) tableModel.getValueAt(row, 7));
        frequenceSpinner.setValue(tableModel.getValueAt(row, 8));
        cabinetCombo.setSelectedItem(tableModel.getValueAt(row, 9));
    }
    
    private void updateCabinetCombo() {
        try {
            List<cabinetMedical.entities.CabinetMedicale> cabinets = chargeController.getAllCabinets();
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
        typeChargeCombo.setSelectedIndex(0);
        categorieCombo.setSelectedIndex(0);
        recurrentCheckBox.setSelected(false);
        frequenceSpinner.setValue(1);
        frequenceSpinner.setEnabled(false);
    }
}
