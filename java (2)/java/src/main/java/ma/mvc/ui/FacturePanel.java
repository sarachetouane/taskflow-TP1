package ma.mvc.ui;

import ma.mvc.controllers.FactureController;
import ma.mvc.dto.FactureDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Changement de JFrame à JPanel pour une meilleure modularité
public class FacturePanel extends JPanel {

    private FactureController controller;
    private JTextField txtId, txtTotale, txtPaye, txtReste, txtStatut, txtIdDM, txtDate, txtMontant;
    private JTable table;
    private DefaultTableModel model;

    public FacturePanel() {
        controller = new FactureController();
        // Suppression des appels JFrame spécifiques (setTitle, setSize, setDefaultCloseOperation)
        initUI();
        // Suppression de setVisible(true) car le JPanel est rendu visible par son conteneur
        startRappelFactures();
    }

    private void initUI() {

        JPanel panelForm = new JPanel(new GridLayout(9, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Facture"));

        txtId = new JTextField();
        txtTotale = new JTextField();
        txtPaye = new JTextField();
        txtReste = new JTextField();
        txtStatut = new JTextField();
        txtIdDM = new JTextField();
        txtDate = new JTextField();
        txtMontant = new JTextField();

        panelForm.add(new JLabel("ID Facture :")); panelForm.add(txtId);
        panelForm.add(new JLabel("Totale Facture :")); panelForm.add(txtTotale);
        panelForm.add(new JLabel("Totale Payée :")); panelForm.add(txtPaye);
        panelForm.add(new JLabel("Reste :")); panelForm.add(txtReste);
        panelForm.add(new JLabel("Statut :")); panelForm.add(txtStatut);
        panelForm.add(new JLabel("ID Dossier Médical :")); panelForm.add(txtIdDM);
        panelForm.add(new JLabel("Date (yyyy-MM-dd HH:mm) :")); panelForm.add(txtDate);
        panelForm.add(new JLabel("Montant Paiement :")); panelForm.add(txtMontant);

        JPanel panelButtons = new JPanel();

        JButton btnAjouter = new JButton("Créer");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        JButton btnPayer = new JButton("Payer");
        JButton btnSearch = new JButton("Rechercher");
        JButton btnRefresh = new JButton("Actualiser");

        panelButtons.add(btnAjouter);
        panelButtons.add(btnModifier);
        panelButtons.add(btnSupprimer);
        panelButtons.add(btnPayer);
        panelButtons.add(btnSearch);
        panelButtons.add(btnRefresh);

        model = new DefaultTableModel(
                new String[]{"ID", "Totale", "Payée", "Reste", "Statut", "Date", "ID DM"}, 0
        ) {
            @Override // Utilisation de l'annotation @Override pour plus de clarté
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                // S'assurer que les valeurs ne sont pas nulles avant de faire toString()
                txtId.setText(safeToString(model.getValueAt(row, 0)));
                txtTotale.setText(safeToString(model.getValueAt(row, 1)));
                txtPaye.setText(safeToString(model.getValueAt(row, 2)));
                txtReste.setText(safeToString(model.getValueAt(row, 3)));
                txtStatut.setText(safeToString(model.getValueAt(row, 4)));
                txtDate.setText(safeToString(model.getValueAt(row, 5)));
                txtIdDM.setText(safeToString(model.getValueAt(row, 6)));
            }
        });

        btnAjouter.addActionListener(e -> creerFacture());
        btnModifier.addActionListener(e -> modifierFacture());
        btnSupprimer.addActionListener(e -> supprimerFacture());
        btnPayer.addActionListener(e -> payerFacture());
        btnSearch.addActionListener(e -> rechercherFacture());
        btnRefresh.addActionListener(e -> refreshTable());

        JPanel top = new JPanel(new BorderLayout());
        top.add(panelForm, BorderLayout.CENTER);
        top.add(panelButtons, BorderLayout.SOUTH);

        // Configuration du layout du JPanel (this)
        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        refreshTable();
    }

    // Helper pour gérer null en table
    private String safeToString(Object value) {
        return value != null ? value.toString() : "";
    }


    private FactureDTO lireChamps() {
        double totale = txtTotale.getText().isEmpty() ? 0 : Double.parseDouble(txtTotale.getText());
        double paye = txtPaye.getText().isEmpty() ? 0 : Double.parseDouble(txtPaye.getText());

        // Calcul du reste et statut basé sur les valeurs lues
        double reste = totale - paye;
        String statut = (paye >= totale) ? "PAYE" : "NON_PAYE";

        LocalDateTime date = txtDate.getText().isEmpty()
                ? LocalDateTime.now()
                : LocalDateTime.parse(txtDate.getText(),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        Long idFacture = txtId.getText().isEmpty() ? null : Long.parseLong(txtId.getText());
        Long idDM = txtIdDM.getText().isEmpty() ? null : Long.parseLong(txtIdDM.getText());

        return new FactureDTO(idFacture, totale, paye, reste, statut, date, idDM);
    }

    private boolean ligneSelectionnee() {
        if (table.getSelectedRow() == -1) {
            message("Sélectionnez une facture.");
            return false;
        }
        return true;
    }

    private void creerFacture() {
        FactureDTO dto = lireChamps();

        if (dto.getTotaleFacture() > 1000) {
            double remise = dto.getTotaleFacture() * 0.05;
            dto.setTotaleFacture(dto.getTotaleFacture() - remise);
            message("Remise de 5% appliquée !");
        }

        controller.ajouterFacture(dto);
        refreshTable();
    }

    private void modifierFacture() {
        if (!ligneSelectionnee()) return;
        controller.modifierFacture(lireChamps());
        refreshTable();
    }

    private void supprimerFacture() {
        if (!ligneSelectionnee()) return;
        try {
            controller.supprimerFacture(Long.parseLong(txtId.getText()));
            refreshTable();
        } catch (NumberFormatException e) {
            message("ID de facture invalide.");
        }
    }

    private void payerFacture() {
        if (!ligneSelectionnee()) return;
        try {
            double montant = Double.parseDouble(txtMontant.getText());
            controller.payerFacture(Long.parseLong(txtId.getText()), montant);
            refreshTable();
        } catch (NumberFormatException e) {
            message("Montant de paiement ou ID de facture invalide.");
        }
    }

    // 🔍 SEARCH
    private void rechercherFacture() {
        if (txtId.getText().isEmpty()) {
            message("Veuillez entrer l'ID de la facture.");
            return;
        }

        long id;
        try {
            id = Long.parseLong(txtId.getText());
        } catch (NumberFormatException e) {
            message("ID de facture invalide.");
            return;
        }

        FactureDTO f = controller.consulterFacture(id);

        if (f == null) {
            message("❌ Facture introuvable.");
            return;
        }

        // Remplir les champs avec les données trouvées
        txtTotale.setText(String.valueOf(f.getTotaleFacture()));
        txtPaye.setText(String.valueOf(f.getTotalePaye()));
        txtReste.setText(String.valueOf(f.getReste()));
        txtStatut.setText(f.getStatut());
        txtIdDM.setText(String.valueOf(f.getIdDM()));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        if (f.getDateFacture() != null) {
            txtDate.setText(f.getDateFacture().format(formatter));
        }

        // Afficher UNIQUEMENT la facture trouvée
        model.setRowCount(0);
        model.addRow(new Object[]{
                f.getIdFacture(),
                f.getTotaleFacture(),
                f.getTotalePaye(),
                f.getReste(),
                f.getStatut(),
                f.getDateFacture() != null ? f.getDateFacture().format(formatter) : "",
                f.getIdDM()
        });

        message("✅ Facture trouvée !");
    }


    private void startRappelFactures() {
        // Le Timer continue de fonctionner
        new Timer(300_000, e -> checkFactures()).start();
    }

    private void checkFactures() {
        for (FactureDTO f : controller.consulterToutes()) {
            if (f.getReste() > 0 && f.getDateFacture() != null && // Ajout d'une vérification de nullité pour getDateFacture
                    java.time.temporal.ChronoUnit.DAYS.between(
                            f.getDateFacture(), LocalDateTime.now()) > 30) {
                message("⚠ Facture " + f.getIdFacture() + " impayée depuis 30 jours");
            }
        }
    }

    private void refreshTable() {
        model.setRowCount(0);
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        for (FactureDTO f : controller.consulterToutes()) {
            model.addRow(new Object[]{
                    f.getIdFacture(),
                    f.getTotaleFacture(),
                    f.getTotalePaye(),
                    f.getReste(),
                    f.getStatut(),
                    f.getDateFacture() != null ? f.getDateFacture().format(df) : "",
                    f.getIdDM()
            });
        }
    }

    // Utilisation de this (le JPanel) comme parent
    private void message(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    // La méthode main utilise maintenant un JFrame pour contenir ce JPanel,
    // permettant de tester le composant FacturePanel.

}