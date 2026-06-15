package com.hospital.factory;

import com.hospital.model.Receptionniste;
import com.hospital.model.Utilisateur;

public class ReceptionnisteFactory extends UserFactory {
    @Override
    public Utilisateur createUser(int id, String nom, String email, String login, String detail) {
        return new Receptionniste(id, nom, email, login);
    }
}
