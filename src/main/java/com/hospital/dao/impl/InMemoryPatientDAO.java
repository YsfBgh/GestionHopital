package com.hospital.dao.impl;

import java.util.ArrayList;
import java.util.List;

import com.hospital.config.DatabaseConnection;
import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;

public class InMemoryPatientDAO implements PatientDAO {
    private final DatabaseConnection database = DatabaseConnection.getInstance();

    @Override
    public List<Patient> findAll() {
        return new ArrayList<Patient>(database.getPatients().values());
    }

    @Override
    public Patient findById(int id) {
        return database.getPatients().get(id);
    }

    @Override
    public void save(Patient patient) {
        database.getPatients().put(patient.getId(), patient);
    }
}
