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

// Changement de JFrame à JPanel
public class AgendaMensuelPanel extends JPanel {

    private final AgendaMensuelController controller = new AgendaMensuelController();
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<Mois> comboMois;

    public AgendaMensuelPanel() {
        // Suppression des appels JFrame (setTitle, setSize, setLocationRelativeTo, setDefaultCloseOperation, setVisible)
        initUI();
        loadData(); // Chargement initial des données
    }

    private void initUI() {
        // Le panneau principal est maintenant 'this' (le JPanel)
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Titre
        JLabel title = new JLabel("📅 Agenda Mensuel", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        add(title, BorderLayout.NORTH);

        // Tableau
        model = new DefaultTableModel(new String[]{"Mois", "Jours non disponibles"}, 0) {
            // Rendre les cellules non éditables
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);
        // Ajout du tableau au centre du JPanel
        add(scroll, BorderLayout.CENTER);

        // Filtrage par mois
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Filtrer par mois :"));
        comboMois = new JComboBox<>(Mois.values());
        comboMois.insertItemAt(null, 0); // option "Tous"
        comboMois.setSelectedIndex(0);
        topPanel.add(comboMois);

        // Créer un panneau pour contenir le titre et le filtre
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(title, BorderLayout.NORTH);
        headerPanel.add(topPanel, BorderLayout.SOUTH);

        add(headerPanel, BorderLayout.NORTH); // Ajouter le panneau d'en-tête

        comboMois.addActionListener(e -> filterByMonth((Mois) comboMois.getSelectedItem()));

        // Boutons
        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Ajouter");
        JButton btnEdit = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        add(btnPanel, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(e -> ajouter());
        btnEdit.addActionListener(e -> modifier());
        btnDelete.addActionListener(e -> supprimer());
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
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une ligne à modifier.", "Attention", JOptionPane.WARNING_MESSAGE);
            return;
        }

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
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une ligne à supprimer.", "Attention", JOptionPane.WARNING_MESSAGE);
            return;
        }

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

        // Lancement de la fenêtre du calendrier
        new CalendrierFrame(mois, joursNonDispo).setVisible(true);
    }


    // Classe interne CalendrierFrame (conservée, mais ne devrait pas dépendre du JPanel parent)
    static class CalendrierFrame extends JFrame {
        public CalendrierFrame(Mois mois, List<Integer> joursNonDispo) {
            setTitle("Calendrier de " + mois);
            setSize(500, 150);
            setLocationRelativeTo(null);
            // Fermeture sur DISPOSE_ON_CLOSE pour ne pas fermer l'application principale
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);

            // On suppose l'année courante
            int annee = java.time.LocalDate.now().getYear();

            // mois.ordinal() + 1 est nécessaire si Mois est une énumération
            // JANVIER=0, FEVRIER=1, etc. (les mois vont de 1 à 12)
            int nombreJours = YearMonth.of(annee, mois.ordinal() + 1).lengthOfMonth();

            // Utilisation d'un GridBagLayout pour une meilleure gestion si le nombre de jours est très grand
            JPanel panel = new JPanel(new GridLayout(0, 7, 5, 5));

            // Afficher les noms des jours de la semaine (optionnel, pour améliorer l'UI)
            String[] joursSemaine = {"Lun", "Mar", "Mer", "Jeu", "Ven", "Sam", "Dim"};
            // for (String jour : joursSemaine) { panel.add(new JLabel(jour, JLabel.CENTER)); }

            for (int i = 1; i <= nombreJours; i++) {
                JButton btn = new JButton(String.valueOf(i));

                // Calculer le jour de la semaine pour le jour i (1=Lundi, 7=Dimanche)
                int jourDeLaSemaine = YearMonth.of(annee, mois.ordinal() + 1)
                        .atDay(i)
                        .getDayOfWeek()
                        .getValue();

                // Vérifier si ce jour de la semaine (1 à 7) est dans la liste des jours non disponibles
                if (joursNonDispo.contains(jourDeLaSemaine)) {
                    btn.setBackground(Color.RED);
                    btn.setForeground(Color.WHITE);
                }
                panel.add(btn);
            }

            JScrollPane scroll = new JScrollPane(panel);
            add(scroll);
            // setVisible(true); est maintenant géré par l'appelant (voirCalendrier())
        }
    }


    // Méthode main modifiée pour tester le JPanel dans un JFrame
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gestion des Agendas Mensuels (Conteneur)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermeture de l'application

            AgendaMensuelPanel panel = new AgendaMensuelPanel();
            frame.add(panel);

            frame.setSize(800, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}