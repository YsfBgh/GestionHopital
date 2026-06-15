package com.hospital.dao.impl;

import java.util.ArrayList;
import java.util.List;

import com.hospital.config.DatabaseConnection;
import com.hospital.dao.RendezVousDAO;
import com.hospital.model.RendezVous;

public class InMemoryRendezVousDAO implements RendezVousDAO {
    private final DatabaseConnection database = DatabaseConnection.getInstance();

    @Override
    public List<RendezVous> findAll() {
        return new ArrayList<RendezVous>(database.getRendezVous().values());
    }

    @Override
    public RendezVous findById(int id) {
        return database.getRendezVous().get(id);
    }

    @Override
    public void save(RendezVous rendezVous) {
        database.getRendezVous().put(rendezVous.getId(), rendezVous);
    }

    @Override
    public void update(RendezVous rendezVous) {
        database.getRendezVous().put(rendezVous.getId(), rendezVous);
    }
}
