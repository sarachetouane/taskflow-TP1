package ma.mvc.ui;

import ma.entities.classes.Antecedent;
import ma.entities.enums.NiveauDeRisque;
import ma.mvc.controllers.AntecedentController;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AntecedentFrame extends JFrame {

    private AntecedentController controller = new AntecedentController();
    private JTable table;
    private DefaultTableModel tableModel;

    public AntecedentFrame() {
        setTitle("Gestion des Antécédents");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Liste des Antécédents", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        mainPanel.add(title, BorderLayout.NORTH);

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

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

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

        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        loadAntecedents();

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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            new AntecedentFrame();
        });
    }

}
