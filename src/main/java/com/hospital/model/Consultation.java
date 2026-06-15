package com.hospital.model;

public class Consultation {
    private int id;
    private RendezVous rendezVous;
    private String diagnostic;
    private String traitement;

    public Consultation(int id, RendezVous rendezVous, String diagnostic, String traitement) {
        this.id = id;
        this.rendezVous = rendezVous;
        this.diagnostic = diagnostic;
        this.traitement = traitement;
    }

    public int getId() {
        return id;
    }

    public RendezVous getRendezVous() {
        return rendezVous;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public String getTraitement() {
        return traitement;
    }
}
