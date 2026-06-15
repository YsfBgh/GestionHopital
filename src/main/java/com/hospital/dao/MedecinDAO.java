package com.hospital.dao;

import java.util.List;

import com.hospital.model.Medecin;

public interface MedecinDAO {
    List<Medecin> findAll();

    Medecin findById(int id);

    void save(Medecin medecin);
}
