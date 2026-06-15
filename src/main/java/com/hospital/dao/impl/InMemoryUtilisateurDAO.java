package com.hospital.dao.impl;

import java.util.ArrayList;
import java.util.List;

import com.hospital.config.DatabaseConnection;
import com.hospital.dao.UtilisateurDAO;
import com.hospital.model.Utilisateur;

public class InMemoryUtilisateurDAO implements UtilisateurDAO {
    private final DatabaseConnection database = DatabaseConnection.getInstance();

    @Override
    public List<Utilisateur> findAll() {
        return new ArrayList<Utilisateur>(database.getUtilisateurs().values());
    }

    @Override
    public void save(Utilisateur utilisateur) {
        database.getUtilisateurs().put(utilisateur.getId(), utilisateur);
    }
}
