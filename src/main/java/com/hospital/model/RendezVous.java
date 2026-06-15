package com.hospital.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RendezVous {
    private int id;
    private Patient patient;
    private Medecin medecin;
    private LocalDateTime dateHeure;
    private String motif;
    private String statut = "PLANIFIE";

    public RendezVous(int id, Patient patient, Medecin medecin, LocalDateTime dateHeure, String motif) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.dateHeure = dateHeure;
        this.motif = motif;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public String getDateHeureAffichee() {
        return dateHeure.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getDateHeureInput() {
        return dateHeure.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
    }

    public String getMotif() {
        return motif;
    }

    public String getStatut() {
        return statut;
    }

    public void annuler() {
        this.statut = "ANNULE";
    }
}
