package ma.cabinetDentaire.mvc.ui.components;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {

    public HeaderPanel(String nomUtilisateur, String role) {

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1000, 80));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        // ================= GAUCHE (photo + nom) =================
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        left.setOpaque(false);

        JLabel photo = new JLabel(loadProfileIcon());
        JLabel name = new JLabel(nomUtilisateur + " (" + role + ")");
        name.setFont(new Font("Segoe UI", Font.BOLD, 16));

        left.add(photo);
        left.add(name);

        // ================= DROITE (notifications) =================
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        right.setOpaque(false);

        JButton btnNotif = new JButton(loadNotifIcon());
        btnNotif.setFocusPainted(false);
        btnNotif.setBorderPainted(false);
        btnNotif.setContentAreaFilled(false);
        btnNotif.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnNotif.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Aucune nouvelle notification",
                        "Notifications",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        right.add(btnNotif);

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.EAST);
    }

    // ================= ICONES =================

    private Icon loadProfileIcon() {
        return resizeIcon(
                new ImageIcon(getClass().getResource("/static/icons/profile.png")),
                48, 48
        );
    }

    private Icon loadNotifIcon() {
        return resizeIcon(
                new ImageIcon(getClass().getResource("/static/icons/notification.png")),
                28, 28
        );
    }

    private Icon resizeIcon(ImageIcon icon, int w, int h) {
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }
}
