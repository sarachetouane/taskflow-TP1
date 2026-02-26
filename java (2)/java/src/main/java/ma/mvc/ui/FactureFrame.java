package ma.mvc.ui;

import ma.mvc.controllers.FactureController;
import ma.mvc.dto.FactureDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FactureFrame extends JFrame {

    private FactureController controller;
    private JTextField txtId, txtTotale, txtPaye, txtReste, txtStatut, txtIdDM, txtDate, txtMontant;
    private JTable table;
    private DefaultTableModel model;

    public FactureFrame() {
        controller = new FactureController();
        setTitle("Gestion des Factures");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
        setVisible(true);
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
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(model.getValueAt(row, 0).toString());
                txtTotale.setText(model.getValueAt(row, 1).toString());
                txtPaye.setText(model.getValueAt(row, 2).toString());
                txtReste.setText(model.getValueAt(row, 3).toString());
                txtStatut.setText(model.getValueAt(row, 4).toString());
                txtDate.setText(model.getValueAt(row, 5).toString());
                txtIdDM.setText(model.getValueAt(row, 6).toString());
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

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        refreshTable();
    }

    private FactureDTO lireChamps() {
        double totale = txtTotale.getText().isEmpty() ? 0 : Double.parseDouble(txtTotale.getText());
        double paye = txtPaye.getText().isEmpty() ? 0 : Double.parseDouble(txtPaye.getText());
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
            message("Sélectionne une facture.");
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
        controller.supprimerFacture(Long.parseLong(txtId.getText()));
        refreshTable();
    }

    private void payerFacture() {
        if (!ligneSelectionnee()) return;
        double montant = Double.parseDouble(txtMontant.getText());
        controller.payerFacture(Long.parseLong(txtId.getText()), montant);
        refreshTable();
    }

    // 🔍 SEARCH
    private void rechercherFacture() {
        if (txtId.getText().isEmpty()) {
            message("Veuillez entrer l'ID de la facture.");
            return;
        }

        long id = Long.parseLong(txtId.getText());

        // 👉 On utilise la méthode EXISTANTE
        FactureDTO f = controller.consulterFacture(id);

        if (f == null) {
            message("❌ Facture introuvable.");
            return;
        }

        // Remplir les champs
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
        new Timer(300_000, e -> checkFactures()).start();
    }

    private void checkFactures() {
        for (FactureDTO f : controller.consulterToutes()) {
            if (f.getReste() > 0 &&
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

    private void message(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FactureFrame::new);
    }
}
