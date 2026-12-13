package main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import ui.PetCareManagementGUI;

/**
 * Entry point for the Pet Care Management System desktop application.
 */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to default Swing look and feel if system L&F is unavailable
        }

        SwingUtilities.invokeLater(() -> {
            new PetCareManagementGUI();
        });
    }
}
