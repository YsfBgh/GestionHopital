package com.hospital.factory;

import com.hospital.model.Admin;
import com.hospital.model.Utilisateur;

public class AdminFactory extends UserFactory {
    @Override
    public Utilisateur createUser(int id, String nom, String email, String login, String detail) {
        return new Admin(id, nom, email, login);
    }
}
