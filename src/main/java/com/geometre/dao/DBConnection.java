package com.geometre.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static Connection conn;

    public static Connection getConnection() {
        try {

            // Charger le driver MySQL (obligatoire pour certains environnements)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Si connexion fermée ou inexistante
            if (conn == null || conn.isClosed()) {

                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/geometre_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
                        "geometre_user",
                        "Geometre@123"
                );

                System.out.println("✔ Connexion MySQL réussie !");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver MySQL introuvable !");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("❌ Erreur connexion MySQL !");
            e.printStackTrace();
        }

        return conn;
    }
}