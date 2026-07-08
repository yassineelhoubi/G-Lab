package com.glab;

import com.glab.controller.MainController;
import com.glab.database.DatabaseManager;
import com.glab.view.MainView;

import javax.swing.*;

/**
 * Entry point for the G-Lab application.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Initialiser la base de données locale SQLite
        DatabaseManager.initialiserBase();

        // 2. Set Look and Feel (Optional but makes it look better)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. Lancer l'interface de l'application sur l'Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView();
            new MainController(view);
            view.setVisible(true);
        });
    }
}
