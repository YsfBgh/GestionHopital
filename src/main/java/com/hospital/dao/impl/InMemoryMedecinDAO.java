package com.hospital.dao.impl;

import java.util.ArrayList;
import java.util.List;

import com.hospital.config.DatabaseConnection;
import com.hospital.dao.MedecinDAO;
import com.hospital.model.Medecin;

public class InMemoryMedecinDAO implements MedecinDAO {
    private final DatabaseConnection database = DatabaseConnection.getInstance();

    @Override
    public List<Medecin> findAll() {
        return new ArrayList<Medecin>(database.getMedecins().values());
    }

    @Override
    public Medecin findById(int id) {
        return database.getMedecins().get(id);
    }

    @Override
    public void save(Medecin medecin) {
        database.getMedecins().put(medecin.getId(), medecin);
    }
}
