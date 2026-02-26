package ma.mvc.ui;
import java.time.YearMonth;

import ma.entities.enums.Mois;
import ma.mvc.controllers.AgendaMensuelController;
import ma.mvc.dto.AgendaMensuelDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AgendaMensuelFrame extends JFrame {

    private final AgendaMensuelController controller = new AgendaMensuelController();
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<Mois> comboMois;

    public AgendaMensuelFrame() {
        setTitle("Gestion des Agendas Mensuels");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Titre
        JLabel title = new JLabel("📅 Agenda Mensuel", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        panel.add(title, BorderLayout.NORTH);

        // Tableau
        model = new DefaultTableModel(new String[]{"Mois", "Jours non disponibles"}, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        // Filtrage par mois
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Filtrer par mois :"));
        comboMois = new JComboBox<>(Mois.values());
        comboMois.insertItemAt(null, 0); // option "Tous"
        comboMois.setSelectedIndex(0);
        topPanel.add(comboMois);
        panel.add(topPanel, BorderLayout.NORTH);

        comboMois.addActionListener(e -> filterByMonth((Mois) comboMois.getSelectedItem()));

        // Boutons
        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Ajouter");
        JButton btnEdit = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");
        JButton btnCalendrier = new JButton("Voir calendrier");
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnCalendrier);
        panel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(panel);
        loadData();

        // Actions
        btnAdd.addActionListener(e -> ajouter());
        btnEdit.addActionListener(e -> modifier());
        btnDelete.addActionListener(e -> supprimer());
        btnCalendrier.addActionListener(e -> voirCalendrier());
    }

    private void loadData() {
        model.setRowCount(0);
        List<AgendaMensuelDTO> list = controller.afficherTous();
        for (AgendaMensuelDTO a : list) {
            String jours = a.getJoursNonDisponible().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            model.addRow(new Object[]{a.getMois(), jours});
        }
    }

    private void filterByMonth(Mois mois) {
        model.setRowCount(0);
        List<AgendaMensuelDTO> list = controller.afficherTous();
        for (AgendaMensuelDTO a : list) {
            if (mois == null || a.getMois() == mois) {
                String jours = a.getJoursNonDisponible().stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(", "));
                model.addRow(new Object[]{a.getMois(), jours});
            }
        }
    }

    private void ajouter() {
        Mois mois = (Mois) JOptionPane.showInputDialog(this, "Sélectionnez le mois :", "Ajouter",
                JOptionPane.QUESTION_MESSAGE, null, Mois.values(), Mois.JANVIER);
        if (mois == null) return;

        String joursInput = JOptionPane.showInputDialog(this, "Entrez les jours non disponibles (1 à 7, ex: 1,2,5) :");
        if (joursInput == null || joursInput.isEmpty()) return;

        List<Integer> jours;
        try {
            jours = Arrays.stream(joursInput.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .filter(d -> d >= 1 && d <= 7)
                    .collect(Collectors.toList());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Format invalide. Entrez uniquement des chiffres entre 1 et 7.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        AgendaMensuelDTO agenda = new AgendaMensuelDTO(mois, jours);
        controller.ajouter(agenda);
        loadData();
    }

    private void modifier() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Mois mois = Mois.valueOf(model.getValueAt(row, 0).toString());
        String newJours = JOptionPane.showInputDialog(this, "Nouveaux jours non disponibles (1 à 7, ex: 1,2,5) :");
        if (newJours == null || newJours.isEmpty()) return;

        List<Integer> jours;
        try {
            jours = Arrays.stream(newJours.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .filter(d -> d >= 1 && d <= 7)
                    .collect(Collectors.toList());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Format invalide. Entrez uniquement des chiffres entre 1 et 7.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        AgendaMensuelDTO agenda = new AgendaMensuelDTO(mois, jours);
        controller.modifier(agenda);
        loadData();
    }

    private void supprimer() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Mois mois = Mois.valueOf(model.getValueAt(row, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this, "Supprimer cet agenda ?", "Confirmer", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            controller.supprimer(mois.name());
            loadData();
        }
    }

    private void voirCalendrier() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un mois pour voir le calendrier.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Mois mois = Mois.valueOf(model.getValueAt(row, 0).toString());
        List<Integer> joursNonDispo = controller.afficherTous().stream()
                .filter(a -> a.getMois() == mois)
                .findFirst()
                .map(AgendaMensuelDTO::getJoursNonDisponible)
                .orElse(List.of());
        new CalendrierFrame(mois, joursNonDispo);
    }


    static class CalendrierFrame extends JFrame {
        public CalendrierFrame(Mois mois, List<Integer> joursNonDispo) {
            setTitle("Calendrier de " + mois);
            setSize(500, 150);
            setLocationRelativeTo(null);

            // On suppose l'année courante
            int annee = java.time.LocalDate.now().getYear();
            int nombreJours = YearMonth.of(annee, mois.ordinal() + 1).lengthOfMonth(); // mois.ordinal()+1 car enum commence à 0

            JPanel panel = new JPanel(new GridLayout(0, 7, 5, 5)); // 7 colonnes, autant de lignes que nécessaire
            for (int i = 1; i <= nombreJours; i++) {
                JButton btn = new JButton(String.valueOf(i));
                if (joursNonDispo.contains(i)) {
                    btn.setBackground(Color.RED);
                    btn.setForeground(Color.WHITE);
                }
                panel.add(btn);
            }

            JScrollPane scroll = new JScrollPane(panel);
            add(scroll);
            setVisible(true);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(AgendaMensuelFrame::new);
    }
}
