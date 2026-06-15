package com.hospital.dao;

import java.util.List;

import com.hospital.model.Patient;

public interface PatientDAO {
    List<Patient> findAll();

    Patient findById(int id);

    void save(Patient patient);
}
