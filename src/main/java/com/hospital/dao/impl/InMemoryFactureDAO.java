package com.hospital.dao.impl;

import java.util.ArrayList;
import java.util.List;

import com.hospital.config.DatabaseConnection;
import com.hospital.dao.FactureDAO;
import com.hospital.model.Facture;

public class InMemoryFactureDAO implements FactureDAO {
    private final DatabaseConnection database = DatabaseConnection.getInstance();

    @Override
    public List<Facture> findAll() {
        return new ArrayList<Facture>(database.getFactures().values());
    }

    @Override
    public Facture findById(int id) {
        return database.getFactures().get(id);
    }

    @Override
    public void save(Facture facture) {
        database.getFactures().put(facture.getId(), facture);
    }
}
