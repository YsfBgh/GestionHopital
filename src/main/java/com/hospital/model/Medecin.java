package com.hospital.model;

public class Medecin extends Utilisateur {
    private String specialite;

    public Medecin(int id, String nom, String email, String login, String specialite) {
        super(id, nom, email, login);
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }

    @Override
    public String getRole() {
        return "MEDECIN";
    }
}
