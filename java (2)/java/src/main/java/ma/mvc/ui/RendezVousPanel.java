package ma.mvc.ui;

import ma.mvc.controllers.RendezvousController;
import ma.mvc.dto.RendezVousDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

// Changement de JFrame à JPanel
public class RendezVousPanel extends JPanel {

    // Rendre le contrôleur final pour plus de sécurité
    private final RendezvousController controller = new RendezvousController();

    private JTable table;
    private DefaultTableModel tableModel;

    // Champs conservés pour l'accès
    private JTextField idField, dateField, heureField, motifField, noteField, statutField, patientField, medecinField;

    public RendezVousPanel() {
        // Suppression des appels JFrame (setTitle, setSize, setDefaultCloseOperation, setLocationRelativeTo)
        setLayout(new BorderLayout()); // Le layout est conservé pour le JPanel

        // --- Table ---
        String[] columns = {"ID", "Date", "Heure", "Motif", "Note Médecin", "Statut", "ID Patient", "ID Médecin"};
        tableModel = new DefaultTableModel(columns, 0) {
            // Rendre les cellules non éditables pour la table d'affichage
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int selectedRow = table.getSelectedRow();

                // Utilisation d'un helper pour gérer les valeurs potentiellement nulles ou vides
                idField.setText(safeToString(table.getValueAt(selectedRow, 0)));
                dateField.setText(safeToString(table.getValueAt(selectedRow, 1)));
                heureField.setText(safeToString(table.getValueAt(selectedRow, 2)));
                motifField.setText(safeToString(table.getValueAt(selectedRow, 3)));
                noteField.setText(safeToString(table.getValueAt(selectedRow, 4)));
                statutField.setText(safeToString(table.getValueAt(selectedRow, 5)));
                patientField.setText(safeToString(table.getValueAt(selectedRow, 6)));
                medecinField.setText(safeToString(table.getValueAt(selectedRow, 7)));
            }
        });

        // --- Inputs ---
        JPanel panel = new JPanel(new GridLayout(3, 1));

        JPanel inputPanel = new JPanel(new GridLayout(2, 8, 5, 5));
        idField = new JTextField();
        dateField = new JTextField();
        heureField = new JTextField();
        motifField = new JTextField();
        noteField = new JTextField();
        statutField = new JTextField();
        patientField = new JTextField();
        medecinField = new JTextField();

        inputPanel.add(new JLabel("ID")); inputPanel.add(new JLabel("Date (YYYY-MM-DD)"));
        inputPanel.add(new JLabel("Heure (HH:MM)")); inputPanel.add(new JLabel("Motif"));
        inputPanel.add(new JLabel("Note")); inputPanel.add(new JLabel("Statut"));
        inputPanel.add(new JLabel("ID Patient")); inputPanel.add(new JLabel("ID Médecin"));

        inputPanel.add(idField); inputPanel.add(dateField);
        inputPanel.add(heureField); inputPanel.add(motifField);
        inputPanel.add(noteField); inputPanel.add(statutField);
        inputPanel.add(patientField); inputPanel.add(medecinField);

        panel.add(inputPanel);

        // --- Buttons ---
        JPanel buttonPanel = new JPanel();
        JButton loadAllBtn = new JButton("Tous les RDV");
        JButton loadAnnulesBtn = new JButton("RDV Annulés");
        JButton addBtn = new JButton("Ajouter");
        JButton updateBtn = new JButton("Modifier");
        JButton cancelBtn = new JButton("Annuler");
        JButton searchBtn = new JButton("Chercher par ID");

        buttonPanel.add(loadAllBtn);
        buttonPanel.add(loadAnnulesBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(cancelBtn);
        buttonPanel.add(searchBtn);

        panel.add(buttonPanel);
        add(panel, BorderLayout.SOUTH);

        // --- Actions ---
        loadAllBtn.addActionListener(e -> loadAll());
        loadAnnulesBtn.addActionListener(e -> loadAnnules());
        addBtn.addActionListener(e -> addRdv());
        updateBtn.addActionListener(e -> updateRdv());
        cancelBtn.addActionListener(e -> cancelRdv());
        searchBtn.addActionListener(e -> searchRdv());

        loadAll();

        // --- Démarrage du rappel automatique ---
        startRappelRdv();
    }

    // Helper pour gérer null/Object en table
    private String safeToString(Object value) {
        return value != null ? value.toString() : "";
    }

    // ---------------- Méthodes existantes ----------------
    private void loadAll() {
        tableModel.setRowCount(0);
        List<RendezVousDTO> rdvs = controller.getAllRdv();
        for (RendezVousDTO r : rdvs) {
            tableModel.addRow(new Object[]{
                    r.getIdRDV(), r.getDateRdv(), r.getHeure(), r.getMotif(),
                    r.getNoteMedecin(), r.getStatut(), r.getIdPatient(), r.getIdMedecin()
            });
        }
    }

    private void loadAnnules() {
        tableModel.setRowCount(0);
        List<RendezVousDTO> rdvs = controller.getAllRdvCan();
        for (RendezVousDTO r : rdvs) {
            tableModel.addRow(new Object[]{
                    r.getIdRDV(), r.getDateRdv(), r.getHeure(), r.getMotif(),
                    r.getNoteMedecin(), r.getStatut(), r.getIdPatient(), r.getIdMedecin()
            });
        }
    }

    private void addRdv() {
        try {
            RendezVousDTO dto = new RendezVousDTO(
                    null,
                    LocalDate.parse(dateField.getText()),
                    LocalTime.parse(heureField.getText()),
                    motifField.getText(),
                    noteField.getText(),
                    statutField.getText(),
                    Long.parseLong(medecinField.getText()),
                    Long.parseLong(patientField.getText())
            );

            if (controller.isJourSature(dto)) {
                JOptionPane.showMessageDialog(
                        this, // Utilisation de this (JPanel) comme parent
                        "Le jour " + dto.getDateRdv() + " est saturé (max 2 RDV)",
                        "Jour saturé",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (!controller.isJourDisponible(dto)) {
                JOptionPane.showMessageDialog(
                        this, // Utilisation de this (JPanel) comme parent
                        " Date non disponible pour le médecin. Veuillez choisir une autre date.",
                        "Jour indisponible",
                        JOptionPane.WARNING_MESSAGE
                );

                // Lancement de la nouvelle Frame/Panel
                AgendaMensuelSecFrame frame = new AgendaMensuelSecFrame();
                frame.setVisible(true);
                return;
            }

            if (controller.addRdv(dto)) {
                JOptionPane.showMessageDialog(this, "✅ RDV ajouté avec succès !");
                loadAll(); // recharge le tableau
            } else {
                JOptionPane.showMessageDialog(
                        this, // Utilisation de this (JPanel) comme parent
                        "⚠ Impossible d'ajouter le RDV. Vérifiez les champs.",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, // Utilisation de this (JPanel) comme parent
                    "⚠ Vérifiez les champs ! Format date: YYYY-MM-DD, heure: HH:MM",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cancelRdv() {
        try {
            Long id = Long.parseLong(idField.getText());
            if(controller.cancelRdv(id)){
                JOptionPane.showMessageDialog(this, "RDV annulé !");
                loadAll();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'annulation !");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Entrez un ID valide !");
        }
    }

    private void updateRdv() {
        try {
            RendezVousDTO dto = new RendezVousDTO(
                    Long.parseLong(idField.getText()),
                    LocalDate.parse(dateField.getText()),
                    LocalTime.parse(heureField.getText()),
                    motifField.getText(),
                    noteField.getText(),
                    statutField.getText(),
                    Long.parseLong(medecinField.getText()),
                    Long.parseLong(patientField.getText())
            );

            if (controller.isJourSature(dto)) {
                JOptionPane.showMessageDialog(
                        this,
                        "❌ Le jour " + dto.getDateRdv() + " est saturé (plus de 15 RDV)",
                        "Jour saturé",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (!controller.isJourDisponible(dto)) {
                JOptionPane.showMessageDialog(
                        this,
                        "❌ Date non disponible. Veuillez choisir une autre date.",
                        "Jour indisponible",
                        JOptionPane.WARNING_MESSAGE
                );

                AgendaMensuelSecFrame frame = new AgendaMensuelSecFrame();
                frame.setVisible(true);
                return;
            }

            if (controller.updateRdv(dto)) {
                JOptionPane.showMessageDialog(this, "✅ RDV modifié !");
                loadAll();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Vérifiez les champs !");
        }
    }

    private void searchRdv() {
        try {
            Long id = Long.parseLong(idField.getText());
            RendezVousDTO r = controller.getRdvById(id);
            tableModel.setRowCount(0);
            if(r != null){
                tableModel.addRow(new Object[]{
                        r.getIdRDV(), r.getDateRdv(), r.getHeure(), r.getMotif(),
                        r.getNoteMedecin(), r.getStatut(), r.getIdPatient(), r.getIdMedecin()
                });
            } else {
                JOptionPane.showMessageDialog(this, "RDV non trouvé !");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Entrez un ID valide !");
        }
    }

    // ---------------- Rappel automatique ----------------
    private void startRappelRdv() {
        Timer timer = new Timer(300_000, e -> checkRdv()); // toutes les 5 minutes
        timer.setInitialDelay(0);
        timer.start();
    }

    private void checkRdv() {
        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);

        List<RendezVousDTO> rdvs = controller.getAllRdv();
        StringBuilder message = new StringBuilder();

        for (RendezVousDTO r : rdvs) {
            if (r.getDateRdv() != null && (r.getDateRdv().equals(today) || r.getDateRdv().equals(tomorrow))) {
                message.append("Rendez-vous à venir:\n")
                        .append("Date: ").append(r.getDateRdv())
                        .append(" Heure: ").append(r.getHeure())
                        .append(" Motif: ").append(r.getMotif())
                        .append(" Patient ID: ").append(r.getIdPatient())
                        .append("\n\n");
            }
        }

        if (message.length() > 0) {
            JOptionPane.showMessageDialog(this, message.toString(), "🔔 Rappel RDV", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // --- Main pour le test dans un conteneur JFrame ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gestion des Rendez-Vous (Conteneur)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            RendezVousPanel panel = new RendezVousPanel();
            frame.add(panel);

            frame.setSize(1000, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}