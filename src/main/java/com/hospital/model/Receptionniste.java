package com.hospital.model;

public class Receptionniste extends Utilisateur {
    public Receptionniste(int id, String nom, String email, String login) {
        super(id, nom, email, login);
    }

    @Override
    public String getRole() {
        return "RECEPTIONNISTE";
    }
}
