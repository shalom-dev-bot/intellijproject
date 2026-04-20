package com.geometre.view;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    public MenuFrame() {

        setTitle("Dashboard - Gestion Géomètre");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // =========================
        // PANEL PRINCIPAL
        // =========================
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));
        add(panel);

        // =========================
        // MENU BAR (DÉROULANT)
        // =========================
        JMenuBar bar = new JMenuBar();

        JMenu menuClient = new JMenu("Clients");
        JMenu menuTerrain = new JMenu("Terrains");
        JMenu menuAffichage = new JMenu("Affichage");
        JMenu menuOption = new JMenu("Options");

        JMenuItem itemClient = new JMenuItem("Gérer Clients");
        JMenuItem itemTerrain = new JMenuItem("Gérer Terrains");
        JMenuItem itemShowClients = new JMenuItem("Afficher Clients");
        JMenuItem itemExit = new JMenuItem("Quitter");

        menuClient.add(itemClient);
        menuTerrain.add(itemTerrain);
        menuAffichage.add(itemShowClients);
        menuOption.add(itemExit);

        bar.add(menuClient);
        bar.add(menuTerrain);
        bar.add(menuAffichage);
        bar.add(menuOption);

        setJMenuBar(bar);

        // =========================
        // HEADER
        // =========================
        JLabel title = new JLabel("📊 Dashboard Géomètre", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        panel.add(title, BorderLayout.NORTH);

        // =========================
        // CENTER (CARDS)
        // =========================
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        centerPanel.setBackground(new Color(30, 30, 30));

        JButton btnClient = createCard("Clients", new Color(0, 102, 204));
        JButton btnTerrain = createCard(" Terrains", new Color(0, 153, 76));
        JButton btnShow = createCard(" Afficher", new Color(255, 153, 0));
        JButton btnExit = createCard(" Quitter", new Color(204, 0, 0));

        centerPanel.add(btnClient);
        centerPanel.add(btnTerrain);
        centerPanel.add(btnShow);
        centerPanel.add(btnExit);

        panel.add(centerPanel, BorderLayout.CENTER);

        // =========================
        // ACTIONS MENU
        // =========================
        itemClient.addActionListener(e -> new ClientFrame());
        itemTerrain.addActionListener(e -> new TerrainFrame());
        itemShowClients.addActionListener(e -> new ClientFrame());

        itemExit.addActionListener(e -> exitApp());

        // =========================
        // ACTIONS BOUTONS
        // =========================
        btnClient.addActionListener(e -> new ClientFrame());
        btnTerrain.addActionListener(e -> new TerrainFrame());
        btnShow.addActionListener(e -> new ClientFrame());
        btnExit.addActionListener(e -> exitApp());

        setVisible(true);
    }

    // =========================
    // BOUTON STYLE CARD
    // =========================
    private JButton createCard(String text, Color color) {

        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));

        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    // =========================
    // EXIT METHOD
    // =========================
    private void exitApp() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Voulez-vous quitter l'application ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}