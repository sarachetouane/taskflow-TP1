package ma.mvc.ui;

import ma.mvc.controllers.RendezvousController;
import ma.mvc.dto.RendezVousDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class RendezVousMedecinPanel extends JPanel {

    // Rendre le contrôleur final pour plus de sécurité
    private final RendezvousController controller = new RendezvousController();

    private JTable table;
    private DefaultTableModel tableModel;

    public RendezVousMedecinPanel() {
        setLayout(new BorderLayout(10, 10)); // Ajout d'un espacement
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Titre ---
        JLabel title = new JLabel("📅 Consultation des Rendez-vous", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(41, 128, 185)); // Couleur professionnelle
        add(title, BorderLayout.NORTH);

        // --- Table ---
        // Les colonnes sont conservées, mais le médecin se concentre sur le patient et le motif
        String[] columns = {"ID RDV", "Date", "Heure", "Motif", "Note Médecin", "Statut", "ID Patient", "ID Médecin"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        // Style de tableau
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Buttons (Affichage & Filtrage uniquement) ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton loadAllBtn = new JButton("Tous les RDV");
        JButton loadAnnulesBtn = new JButton("RDV Annulés");
        JButton btnRefresh = new JButton("Actualiser");

        // Style des boutons
        JButton[] buttons = {loadAllBtn, loadAnnulesBtn, btnRefresh};
        for (JButton btn : buttons) {
            btn.setBackground(new Color(41, 128, 185));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Tahoma", Font.BOLD, 14));
            btn.setPreferredSize(new Dimension(160, 35));
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.SOUTH);

        // --- Actions ---
        loadAllBtn.addActionListener(e -> loadAll());
        loadAnnulesBtn.addActionListener(e -> loadAnnules());
        btnRefresh.addActionListener(e -> loadAll());

        // Chargement initial
        loadAll();

        // --- Démarrage du rappel automatique ---
        startRappelRdv();
    }

    // NOTE: Les méthodes CRUD (addRdv, updateRdv, cancelRdv, searchRdv) et les champs de saisie ont été supprimés.

    // ---------------- Méthodes de chargement conservées ----------------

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


    // ---------------- Rappel automatique conservé ----------------
    private void startRappelRdv() {
        // Le timer tourne toutes les 5 minutes (300 000 ms)
        Timer timer = new Timer(300_000, e -> checkRdv());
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

        // Utilisation de this (JPanel) comme parent pour le JOptionPane
        if (message.length() > 0) {
            JOptionPane.showMessageDialog(this, message.toString(), "🔔 Rappel RDV", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // --- Main pour le test dans un conteneur JFrame ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Rendez-vous Médecin (Visualisation Seule)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            RendezVousMedecinPanel panel = new RendezVousMedecinPanel();
            frame.add(panel);

            frame.setSize(900, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}