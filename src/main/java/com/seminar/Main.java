package com.seminar; // Matches its folder

import com.seminar.ui.AuthPage; // Tells Main to find AuthPage in the ui sub-folder
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AuthPage auth = new AuthPage();
            auth.setVisible(true);
        });
    }
}