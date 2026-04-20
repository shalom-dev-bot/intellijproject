package com.geometre.view;

import com.geometre.dao.ClientDAO;
import com.geometre.dao.TerrainDAO;
import com.geometre.model.Client;
import com.geometre.model.Terrain;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TerrainFrame extends JFrame {

    JTextField adrField, supField, vendeurField;
    JComboBox<Client> clientBox;

    JTable table;
    DefaultTableModel model;

    TerrainDAO terrainDAO = new TerrainDAO();
    ClientDAO clientDAO = new ClientDAO();

    public TerrainFrame() {

        setTitle("Gestion des Terrains");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // PANEL PRINCIPAL
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));
        add(panel);

        // =========================
        // TOP PANEL (FORM)
        // =========================
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Informations Terrain"));
        formPanel.setBackground(new Color(40, 40, 40));

        adrField = new JTextField();
        supField = new JTextField();
        vendeurField = new JTextField();
        clientBox = new JComboBox<>();

        formPanel.add(createLabel("Adresse"));
        formPanel.add(createLabel("Superficie"));
        formPanel.add(createLabel("Vendeur"));
        formPanel.add(createLabel("Client"));

        formPanel.add(adrField);
        formPanel.add(supField);
        formPanel.add(vendeurField);
        formPanel.add(clientBox);

        panel.add(formPanel, BorderLayout.NORTH);

        // =========================
        // CENTER (TABLE)
        // =========================
        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Adresse");
        model.addColumn("Superficie");
        model.addColumn("Vendeur");
        model.addColumn("Client ID");

        table.setRowHeight(25);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(0, 120, 215));

        JScrollPane sp = new JScrollPane(table);
        panel.add(sp, BorderLayout.CENTER);

        // =========================
        // BUTTON PANEL
        // =========================
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(30, 30, 30));

        JButton save = createButton("Ajouter", new Color(0, 153, 76));
        JButton update = createButton("Modifier", new Color(0, 102, 204));
        JButton delete = createButton("Supprimer", new Color(204, 0, 0));

        btnPanel.add(save);
        btnPanel.add(update);
        btnPanel.add(delete);

        panel.add(btnPanel, BorderLayout.SOUTH);

        // =========================
        // LOAD DATA
        // =========================
        loadClients();
        loadData();

        // =========================
        // TABLE SELECT
        // =========================
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();

            if (row != -1) {
                adrField.setText(model.getValueAt(row, 1).toString());
                supField.setText(model.getValueAt(row, 2).toString());
                vendeurField.setText(model.getValueAt(row, 3).toString());
            }
        });

        // =========================
        // INSERT
        // =========================
        save.addActionListener(e -> {
            try {

                if (adrField.getText().isEmpty()
                        || supField.getText().isEmpty()
                        || vendeurField.getText().isEmpty()
                        || clientBox.getSelectedItem() == null) {

                    JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires !");
                    return;
                }

                double superficie;

                try {
                    superficie = Double.parseDouble(supField.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Superficie invalide !");
                    return;
                }

                Client c = (Client) clientBox.getSelectedItem();

                Terrain t = new Terrain();
                t.setAdresseTerrain(adrField.getText());
                t.setSuperficie(superficie);
                t.setNomVendeur(vendeurField.getText());
                t.setIdClient(c.getIdClient());

                terrainDAO.insert(t);

                JOptionPane.showMessageDialog(this, "Ajout réussi !");
                clearFields();
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // =========================
        // DELETE
        // =========================
        delete.addActionListener(e -> {
            try {
                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Sélectionnez un terrain !");
                    return;
                }

                int id = Integer.parseInt(model.getValueAt(row, 0).toString());

                terrainDAO.delete(id);

                JOptionPane.showMessageDialog(this, "Supprimé !");
                clearFields();
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // =========================
        // UPDATE
        // =========================
        update.addActionListener(e -> {
            try {
                int row = table.getSelectedRow();

                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Sélectionnez un terrain !");
                    return;
                }

                double superficie;

                try {
                    superficie = Double.parseDouble(supField.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Superficie invalide !");
                    return;
                }

                Client c = (Client) clientBox.getSelectedItem();

                Terrain t = new Terrain();
                t.setIdTerrain(Integer.parseInt(model.getValueAt(row, 0).toString()));
                t.setAdresseTerrain(adrField.getText());
                t.setSuperficie(superficie);
                t.setNomVendeur(vendeurField.getText());
                t.setIdClient(c.getIdClient());

                terrainDAO.update(t);

                JOptionPane.showMessageDialog(this, "Modification réussie !");
                clearFields();
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }

    // =========================
    // UI HELPERS
    // =========================
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        return label;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        return btn;
    }

    // =========================
    // LOAD CLIENTS
    // =========================
    private void loadClients() {
        try {
            clientBox.removeAllItems();

            List<Client> list = clientDAO.getAll();
            for (Client c : list) {
                clientBox.addItem(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // LOAD DATA
    // =========================
    private void loadData() {
        try {
            model.setRowCount(0);

            List<Terrain> list = terrainDAO.getAll();

            for (Terrain t : list) {
                model.addRow(new Object[]{
                        t.getIdTerrain(),
                        t.getAdresseTerrain(),
                        t.getSuperficie(),
                        t.getNomVendeur(),
                        t.getIdClient()
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // CLEAR
    // =========================
    private void clearFields() {
        adrField.setText("");
        supField.setText("");
        vendeurField.setText("");
    }
}