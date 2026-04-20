package com.geometre.model;

public class Terrain {

    private int idTerrain;
    private String adresseTerrain;
    private double superficie;
    private String nomVendeur;
    private int idClient;

    // =====================
    // CONSTRUCTEURS
    // =====================
    public Terrain() {}

    public Terrain(int idTerrain, String adresseTerrain, double superficie, String nomVendeur, int idClient) {
        this.idTerrain = idTerrain;
        this.adresseTerrain = adresseTerrain;
        this.superficie = superficie;
        this.nomVendeur = nomVendeur;
        this.idClient = idClient;
    }

    // =====================
    // GETTERS & SETTERS
    // =====================

    public int getIdTerrain() {
        return idTerrain;
    }

    public void setIdTerrain(int idTerrain) {
        this.idTerrain = idTerrain;
    }

    public String getAdresseTerrain() {
        return adresseTerrain;
    }

    public void setAdresseTerrain(String adresseTerrain) {
        this.adresseTerrain = adresseTerrain;
    }

    public double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(double superficie) {
        this.superficie = superficie;
    }

    public String getNomVendeur() {
        return nomVendeur;
    }

    public void setNomVendeur(String nomVendeur) {
        this.nomVendeur = nomVendeur;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    // =====================
    // AFFICHAGE COMBOBOX (IMPORTANT)
    // =====================
    @Override
    public String toString() {
        return adresseTerrain + " - " + nomVendeur;
    }
}