package com.seminar.ui; // Correct Maven package path

import javax.swing.*;
import java.awt.*;

public class AuthPage extends JFrame {

    public AuthPage() {
        // Window Setup
        setTitle("System Login");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE); // Set background to white

        // Use GridBagLayout for precise positioning
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20); // Add padding
        gbc.fill = GridBagConstraints.HORIZONTAL; // Make components stretch horizontally
        gbc.gridx = 0; // Everything stays in one column

        // --- Email Label ---
        gbc.gridy = 0;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(emailLabel, gbc);

        // --- Email Text Field ---
        gbc.gridy = 1;
        JTextField emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(0, 35)); // Make it taller
        add(emailField, gbc);

        // --- Password Label ---
        gbc.gridy = 2;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(passLabel, gbc);

        // --- Password Field ---
        gbc.gridy = 3;
        JPasswordField passField = new JPasswordField(20);
        passField.setPreferredSize(new Dimension(0, 35));
        add(passField, gbc);

        // --- Buttons Panel (To put Login and Register side-by-side) ---
        gbc.gridy = 4;
        gbc.insets = new Insets(30, 20, 10, 20); // More space above buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        buttonPanel.setBackground(Color.WHITE);

        // Login Button
        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(40, 110, 210)); // Blue color
        loginBtn.setForeground(Color.WHITE); // White text
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));

        // Register Button
        JButton registerBtn = new JButton("Register");
        registerBtn.setFocusPainted(false);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 14));

        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);

        add(buttonPanel, gbc);
    }
}