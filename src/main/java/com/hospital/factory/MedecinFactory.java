package com.hospital.factory;

import com.hospital.model.Medecin;
import com.hospital.model.Utilisateur;

public class MedecinFactory extends UserFactory {
    @Override
    public Utilisateur createUser(int id, String nom, String email, String login, String detail) {
        String specialite = detail == null || detail.trim().isEmpty() ? "Generaliste" : detail;
        return new Medecin(id, nom, email, login, specialite);
    }
}
