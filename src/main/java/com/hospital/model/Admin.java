package com.hospital.model;

public class Admin extends Utilisateur {
    public Admin(int id, String nom, String email, String login) {
        super(id, nom, email, login);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
