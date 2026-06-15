package com.hospital.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Facture {
    private int id;
    private Patient patient;
    private RendezVous rendezVous;
    private BigDecimal montant;
    private String statut = "NON_PAYEE";
    private String modePaiement;
    private LocalDateTime dateCreation = LocalDateTime.now();

    public Facture(int id, Patient patient, RendezVous rendezVous, BigDecimal montant) {
        this.id = id;
        this.patient = patient;
        this.rendezVous = rendezVous;
        this.montant = montant;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public RendezVous getRendezVous() {
        return rendezVous;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public String getStatut() {
        return statut;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void marquerPayee(String modePaiement) {
        this.modePaiement = modePaiement;
        this.statut = "PAYEE";
    }
}
