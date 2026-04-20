package com.geometre.view;

import com.geometre.dao.ClientDAO;
import com.geometre.model.Client;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientFrame extends JFrame {

    JTextField nomField, telField, adresseField;
    JTable table;
    DefaultTableModel model;

    ClientDAO dao = new ClientDAO();

    public ClientFrame() {

        setTitle("Gestion Clients");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBorder(new EmptyBorder(10,10,10,10));
        mainPanel.setBackground(new Color(245,245,245));
        setContentPane(mainPanel);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(3,2,10,10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Informations Client"));
        formPanel.setBackground(Color.WHITE);

        nomField = new JTextField();
        telField = new JTextField();
        adresseField = new JTextField();

        formPanel.add(new JLabel("Nom"));
        formPanel.add(nomField);
        formPanel.add(new JLabel("Téléphone"));
        formPanel.add(telField);
        formPanel.add(new JLabel("Adresse"));
        formPanel.add(adresseField);

        mainPanel.add(formPanel, BorderLayout.NORTH);

        // ===== BUTTON PANEL =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setBackground(new Color(245,245,245));

        JButton save = createButton("Enregistrer", new Color(46,204,113));
        JButton update = createButton("Modifier", new Color(52,152,219));
        JButton delete = createButton("Supprimer", new Color(231,76,60));
        JButton refresh = createButton("Actualiser", new Color(155,89,182));

        btnPanel.add(save);
        btnPanel.add(update);
        btnPanel.add(delete);
        btnPanel.add(refresh);

        mainPanel.add(btnPanel, BorderLayout.CENTER);

        // ===== TABLE =====
        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Nom");
        model.addColumn("Téléphone");
        model.addColumn("Adresse");

        table.setRowHeight(25);
        table.setSelectionBackground(new Color(52,152,219));
        table.setSelectionForeground(Color.WHITE);

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Liste des Clients"));

        mainPanel.add(sp, BorderLayout.SOUTH);

        // ===== SELECTION TABLE =====
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                nomField.setText(model.getValueAt(row, 1).toString());
                telField.setText(model.getValueAt(row, 2).toString());
                adresseField.setText(model.getValueAt(row, 3).toString());
            }
        });

        // ===== INSERT =====
        save.addActionListener(e -> {
            if (nomField.getText().isEmpty() ||
                    telField.getText().isEmpty() ||
                    adresseField.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Champs obligatoires !");
                return;
            }

            try {
                Client c = new Client();
                c.setNomClient(nomField.getText());
                c.setTelephone(telField.getText());
                c.setAdresseClient(adresseField.getText());

                dao.insert(c);

                JOptionPane.showMessageDialog(this, "✔ Ajout réussi !");
                clearFields();
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ===== DELETE =====
        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionne une ligne !");
                return;
            }

            try {
                int id = (int) model.getValueAt(row, 0);
                dao.delete(id);

                JOptionPane.showMessageDialog(this, "✔ Supprimé !");
                clearFields();
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ===== UPDATE =====
        update.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionne une ligne !");
                return;
            }

            try {
                Client c = new Client();
                c.setIdClient((int) model.getValueAt(row, 0));
                c.setNomClient(nomField.getText());
                c.setTelephone(telField.getText());
                c.setAdresseClient(adresseField.getText());

                dao.update(c);

                JOptionPane.showMessageDialog(this, "✔ Modifié !");
                clearFields();
                loadData();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        refresh.addActionListener(e -> loadData());

        loadData();
        setVisible(true);
    }

    // ===== BUTTON STYLE =====
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        return btn;
    }

    // ===== LOAD DATA =====
    private void loadData() {
        try {
            model.setRowCount(0);

            List<Client> list = dao.getAll();

            for (Client c : list) {
                model.addRow(new Object[]{
                        c.getIdClient(),
                        c.getNomClient(),
                        c.getTelephone(),
                        c.getAdresseClient()
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        nomField.setText("");
        telField.setText("");
        adresseField.setText("");
    }
}