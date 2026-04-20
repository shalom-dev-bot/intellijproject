package com.geometre.dao;

import com.geometre.model.Terrain;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TerrainDAO {


    // INSERT TERRAIN
    public void insert(Terrain t) {

        String sql = "INSERT INTO terrain(adresse_terrain, superficie, nom_vendeur, id_client) VALUES(?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            ps.setString(1, t.getAdresseTerrain());
            ps.setDouble(2, t.getSuperficie());
            ps.setString(3, t.getNomVendeur());
            ps.setInt(4, t.getIdClient());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // UPDATE TERRAIN

    public void update(Terrain t) {

        String sql = "UPDATE terrain SET adresse_terrain=?, superficie=?, nom_vendeur=?, id_client=? WHERE id_terrain=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            ps.setString(1, t.getAdresseTerrain());
            ps.setDouble(2, t.getSuperficie());
            ps.setString(3, t.getNomVendeur());
            ps.setInt(4, t.getIdClient());
            ps.setInt(5, t.getIdTerrain());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // DELETE TERRAIN

    public void delete(int id) {

        String sql = "DELETE FROM terrain WHERE id_terrain=?";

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


    public List<Terrain> getAll() {

        List<Terrain> list = new ArrayList<>();
        String sql = "SELECT * FROM terrain";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (conn == null) {
                throw new SQLException("Connexion BD indisponible");
            }

            while (rs.next()) {
                list.add(new Terrain(
                        rs.getInt("id_terrain"),
                        rs.getString("adresse_terrain"),
                        rs.getDouble("superficie"),
                        rs.getString("nom_vendeur"),
                        rs.getInt("id_client")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}