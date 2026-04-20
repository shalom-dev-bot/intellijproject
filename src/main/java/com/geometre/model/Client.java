package com.geometre.model;

public class Client {

    private int idClient;
    private String nomClient;
    private String telephone;
    private String adresseClient;

    // =====================
    // CONSTRUCTEURS
    // =====================
    public Client() {}

    public Client(int idClient, String nomClient, String telephone, String adresseClient) {
        this.idClient = idClient;
        this.nomClient = nomClient;
        this.telephone = telephone;
        this.adresseClient = adresseClient;
    }

    // =====================
    // GETTERS / SETTERS
    // =====================
    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresseClient() {
        return adresseClient;
    }

    public void setAdresseClient(String adresseClient) {
        this.adresseClient = adresseClient;
    }

    // =====================
    // AFFICHAGE PRO (IMPORTANT POUR COMBOBOX)
    // =====================
    @Override
    public String toString() {
        return nomClient + " (" + idClient + ")";
    }
}