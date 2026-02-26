package ma.dentalTech.mvc.ui;

import ma.dentalTech.mvc.ui.login.LoginFrame;

import javax.swing.*;

public class MainFrame {

    public static void main(String[] args) {

        // Look & Feel (اختياري)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new LoginFrame(); // نقطة البداية
        });
    }
}
