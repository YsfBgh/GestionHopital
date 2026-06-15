package com.hospital.dao;

import java.util.List;

import com.hospital.model.Utilisateur;

public interface UtilisateurDAO {
    List<Utilisateur> findAll();

    void save(Utilisateur utilisateur);
}
