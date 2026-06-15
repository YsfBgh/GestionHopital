package com.hospital.config;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import com.hospital.model.Facture;
import com.hospital.model.Medecin;
import com.hospital.model.Patient;
import com.hospital.model.RendezVous;
import com.hospital.model.Utilisateur;
import com.hospital.factory.UserFactoryProvider;

public class DatabaseConnection {
    private static DatabaseConnection instance;

    private final AtomicInteger patientSequence = new AtomicInteger(1);
    private final AtomicInteger rendezVousSequence = new AtomicInteger(1);
    private final AtomicInteger factureSequence = new AtomicInteger(1);
    private final AtomicInteger utilisateurSequence = new AtomicInteger(1);

    private final Map<Integer, Patient> patients = new LinkedHashMap<Integer, Patient>();
    private final Map<Integer, Medecin> medecins = new LinkedHashMap<Integer, Medecin>();
    private final Map<Integer, RendezVous> rendezVous = new LinkedHashMap<Integer, RendezVous>();
    private final Map<Integer, Facture> factures = new LinkedHashMap<Integer, Facture>();
    private final Map<Integer, Utilisateur> utilisateurs = new LinkedHashMap<Integer, Utilisateur>();
    private final List<String> notifications = new ArrayList<String>();

    private DatabaseConnection() {
        seedData();
    }

    // Singleton : une seule source de donnees partagee par les DAO.
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public int nextPatientId() {
        return patientSequence.getAndIncrement();
    }

    public int nextRendezVousId() {
        return rendezVousSequence.getAndIncrement();
    }

    public int nextFactureId() {
        return factureSequence.getAndIncrement();
    }

    public int nextUtilisateurId() {
        return utilisateurSequence.getAndIncrement();
    }

    public Map<Integer, Patient> getPatients() {
        return patients;
    }

    public Map<Integer, Medecin> getMedecins() {
        return medecins;
    }

    public Map<Integer, RendezVous> getRendezVous() {
        return rendezVous;
    }

    public Map<Integer, Facture> getFactures() {
        return factures;
    }

    public Map<Integer, Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    public List<String> getNotifications() {
        return notifications;
    }

    private void seedData() {
        Utilisateur admin = UserFactoryProvider.getFactory("ADMIN")
                .createUser(nextUtilisateurId(), "Admin Principal", "admin@hopital.ma", "admin", "");
        admin.setPassword("admin");
        Medecin medecin = (Medecin) UserFactoryProvider.getFactory("MEDECIN")
                .createUser(nextUtilisateurId(), "Dr Amine El Fassi", "amine@hopital.ma", "dr.amine", "Cardiologie");
        medecin.setPassword("medecin");
        Utilisateur receptionniste = UserFactoryProvider.getFactory("RECEPTIONNISTE")
                .createUser(nextUtilisateurId(), "Sara Benali", "sara@hopital.ma", "sara", "");
        receptionniste.setPassword("sara");

        utilisateurs.put(admin.getId(), admin);
        utilisateurs.put(receptionniste.getId(), receptionniste);
        utilisateurs.put(medecin.getId(), medecin);
        medecins.put(medecin.getId(), medecin);

        Patient patient = new Patient(nextPatientId(), "Alaoui", "Yassine", "yassine@example.com", "0600000000", 32,
                "Casablanca");
        patients.put(patient.getId(), patient);

        RendezVous rdv = new RendezVous(nextRendezVousId(), patient, medecin,
                LocalDateTime.now().plusDays(1).withSecond(0).withNano(0), "Controle medical");
        rendezVous.put(rdv.getId(), rdv);

        Facture facture = new Facture(nextFactureId(), patient, rdv, new BigDecimal("300.00"));
        factures.put(facture.getId(), facture);
    }
}
