package com.geometre.view;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Connexion");
        setSize(420, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // PANEL PRINCIPAL (centre)
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30, 30, 30));
        add(mainPanel);

        // =========================
        // CARD (boîte blanche centrée)
        // =========================
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(300, 220));
        card.setBackground(new Color(45, 45, 45));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        mainPanel.add(card);

        // =========================
        // TITRE
        // =========================
        JLabel title = new JLabel("Connexion");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        card.add(title);
        card.add(Box.createVerticalStrut(20));

        // =========================
        // USERNAME
        // =========================
        JLabel userLabel = createLabel("Username");
        JTextField user = createField();

        card.add(userLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(user);
        card.add(Box.createVerticalStrut(15));

        // =========================
        // PASSWORD
        // =========================
        JLabel passLabel = createLabel("Password");
        JPasswordField pass = new JPasswordField();
        styleField(pass);

        card.add(passLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(pass);
        card.add(Box.createVerticalStrut(20));

        // =========================
        // BUTTON
        // =========================
        JButton login = new JButton("Se connecter");
        login.setAlignmentX(Component.CENTER_ALIGNMENT);
        login.setMaximumSize(new Dimension(200, 35));
        login.setBackground(new Color(0, 120, 215));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setFont(new Font("Arial", Font.BOLD, 14));

        card.add(login);

        // =========================
        // ACTION
        // =========================
        login.addActionListener(e -> {

            String username = user.getText();
            String password = new String(pass.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Champs obligatoires !");
                return;
            }

            if (username.equals("admin") && password.equals("admin")) {

                JOptionPane.showMessageDialog(this, "Connexion réussie !");
                new MenuFrame();
                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Identifiants incorrects !");
            }
        });

        setVisible(true);
    }

    // =========================
    // STYLE LABEL
    // =========================
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        return label;
    }

    // =========================
    // STYLE FIELD
    // =========================
    private JTextField createField() {
        JTextField field = new JTextField();
        styleField(field);
        return field;
    }

    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        field.setBackground(new Color(60, 60, 60));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
    }
}