package com.geometre.dao;

import com.geometre.model.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {

    // =====================
    // INSERT CLIENT
    public void insert(Client c) {

        String sql = "INSERT INTO client(nom_client, telephone, adresse_client) VALUES(?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            ps.setString(1, c.getNomClient());
            ps.setString(2, c.getTelephone());
            ps.setString(3, c.getAdresseClient());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // UPDATE CLIENT

    public void update(Client c) {

        String sql = "UPDATE client SET nom_client=?, telephone=?, adresse_client=? WHERE id_client=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            ps.setString(1, c.getNomClient());
            ps.setString(2, c.getTelephone());
            ps.setString(3, c.getAdresseClient());
            ps.setInt(4, c.getIdClient());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // DELETE CLIENT
    public void delete(int id) {

        String sql = "DELETE FROM client WHERE id_client=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // SELECT ALL CLIENTS
    public List<Client> getAll() {

        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM client";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            while (rs.next()) {
                list.add(new Client(
                        rs.getInt("id_client"),
                        rs.getString("nom_client"),
                        rs.getString("telephone"),
                        rs.getString("adresse_client")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}