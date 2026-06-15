package com.hospital.dao;

import java.util.List;

import com.hospital.model.Facture;

public interface FactureDAO {
    List<Facture> findAll();

    Facture findById(int id);

    void save(Facture facture);
}
