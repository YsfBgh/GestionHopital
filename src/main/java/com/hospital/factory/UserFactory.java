package com.hospital.factory;

import com.hospital.model.Utilisateur;

public abstract class UserFactory {
    // Factory Method : chaque sous-classe choisit le type d'utilisateur a creer.
    public abstract Utilisateur createUser(int id, String nom, String email, String login, String detail);
}
