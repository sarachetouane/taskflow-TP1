package ma.mvc.ui;

import ma.mvc.controllers.AgendaMensuelController;
import ma.mvc.dto.AgendaMensuelDTO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class AgendaMensuelSecFrame extends JFrame {

    private final AgendaMensuelController controller = new AgendaMensuelController();
    private JTable table;
    private DefaultTableModel model;

    public AgendaMensuelSecFrame() {
        setTitle("Agenda Mensuel - Consultation");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("📅 Agenda Mensuel", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        panel.add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Mois", "Jours non disponibles"}, 0
        );
        table = new JTable(model);
        table.setRowHeight(25);
        table.setEnabled(false);

        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        loadData();


        add(panel);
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AgendaMensuelSecFrame::new);
    }
}
