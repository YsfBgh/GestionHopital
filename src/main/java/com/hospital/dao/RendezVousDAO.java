package com.hospital.dao;

import java.util.List;

import com.hospital.model.RendezVous;

public interface RendezVousDAO {
    List<RendezVous> findAll();

    RendezVous findById(int id);

    void save(RendezVous rendezVous);

    void update(RendezVous rendezVous);
}
