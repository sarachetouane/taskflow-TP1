package ma.mvc.ui;

import ma.entities.classes.Antecedent;
import ma.entities.enums.NiveauDeRisque;
import ma.mvc.controllers.AntecedentController;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// Changement de JFrame à JPanel
public class AntecedentPanel extends JPanel {

    private final AntecedentController controller = new AntecedentController();
    private JTable table;
    private DefaultTableModel tableModel;

    public AntecedentPanel() {
        // Suppression des appels JFrame (setTitle, setSize, setLocationRelativeTo, setDefaultCloseOperation)
        initUI();
        loadAntecedents(); // Chargement initial des données
    }

    private void initUI() {
        // Le panneau principal est 'this' (le JPanel)
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Liste des Antécédents", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        add(title, BorderLayout.NORTH); // Ajout au JPanel (this)

        String[] columns = {"ID", "Nom", "Catégorie", "Niveau de Risque"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);

        // Rendu des cellules (inchangé)
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER); // Ajout au JPanel (this)

        // Panneau de boutons (inchangé)
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonsPanel.setBackground(new Color(245, 245, 245));

        JButton btnAdd = new JButton("Ajouter");
        JButton btnEdit = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");

        JButton[] buttons = {btnAdd, btnEdit, btnDelete};
        for (JButton btn : buttons) {
            btn.setBackground(new Color(0, 102, 204));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Tahoma", Font.BOLD, 14));
            btn.setPreferredSize(new Dimension(130, 35));
        }

        buttonsPanel.add(btnAdd);
        buttonsPanel.add(btnEdit);
        buttonsPanel.add(btnDelete);

        add(buttonsPanel, BorderLayout.SOUTH); // Ajout au JPanel (this)

        // Actions
        btnAdd.addActionListener(e -> ajouterAntecedent());
        btnEdit.addActionListener(e -> modifierAntecedent());
        btnDelete.addActionListener(e -> supprimerAntecedent());
    }

    private void loadAntecedents() {
        tableModel.setRowCount(0);
        List<Antecedent> list = controller.afficherTous();
        for (Antecedent a : list) {
            tableModel.addRow(new Object[]{
                    a.getId_Antecedent(),
                    a.getNom(),
                    a.getCategorie(),
                    a.getNiveauDeRisque()
            });
        }
    }

    private void ajouterAntecedent() {
        // Utilisation de 'this' (le JPanel) comme composant parent pour les dialogues
        String nom = JOptionPane.showInputDialog(this, "Nom de l'antécédent :");
        String categorie = JOptionPane.showInputDialog(this, "Catégorie :");
        NiveauDeRisque niveau = (NiveauDeRisque) JOptionPane.showInputDialog(
                this,
                "Niveau de risque :",
                "Sélection",
                JOptionPane.QUESTION_MESSAGE,
                null,
                NiveauDeRisque.values(),
                NiveauDeRisque.FAIBLE
        );

        if (nom != null && categorie != null && niveau != null) {
            Antecedent a = new Antecedent(null, nom, categorie, niveau);
            boolean success = controller.ajouter(a);
            if (success) JOptionPane.showMessageDialog(this, "✅ Antécédent ajouté !");
            else JOptionPane.showMessageDialog(this, "❌ Échec de l'ajout !");
            loadAntecedents();
        }
    }

    private void modifierAntecedent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) { JOptionPane.showMessageDialog(this, "Sélectionnez un antécédent !"); return; }

        Long id = (Long) tableModel.getValueAt(selectedRow, 0);
        Antecedent a = controller.afficherTous().stream()
                .filter(ant -> ant.getId_Antecedent().equals(id))
                .findFirst()
                .orElse(null);

        if (a != null) {
            String nom = JOptionPane.showInputDialog(this, "Nom :", a.getNom());
            String categorie = JOptionPane.showInputDialog(this, "Catégorie :", a.getCategorie());
            NiveauDeRisque niveau = (NiveauDeRisque) JOptionPane.showInputDialog(
                    this,
                    "Niveau de risque :",
                    "Sélection",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    NiveauDeRisque.values(),
                    a.getNiveauDeRisque()
            );

            if (nom != null && categorie != null && niveau != null) {
                a.setNom(nom);
                a.setCategorie(categorie);
                a.setNiveauDeRisque(niveau);
                boolean success = controller.modifier(a);
                if (success) JOptionPane.showMessageDialog(this, "✅ Antécédent modifié !");
                else JOptionPane.showMessageDialog(this, "❌ Échec !");
                loadAntecedents();
            }
        }
    }

    private void supprimerAntecedent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) { JOptionPane.showMessageDialog(this, "Sélectionnez un antécédent !"); return; }

        int confirm = JOptionPane.showConfirmDialog(this, "Voulez-vous supprimer cet antécédent ?", "Confirmer", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Long id = (Long) tableModel.getValueAt(selectedRow, 0);
            boolean success = controller.supprimer(id);
            if (success) JOptionPane.showMessageDialog(this, "✅ Antécédent supprimé !");
            else JOptionPane.showMessageDialog(this, "❌ Échec !");
            loadAntecedents();
        }
    }

    // Méthode main pour tester le JPanel dans un JFrame conteneur
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            JFrame frame = new JFrame("Gestion des Antécédents (Conteneur)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            AntecedentPanel panel = new AntecedentPanel();
            frame.add(panel);

            frame.setSize(800, 400);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}