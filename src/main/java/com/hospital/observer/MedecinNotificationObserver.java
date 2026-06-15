package com.hospital.observer;

import com.hospital.config.DatabaseConnection;
import com.hospital.model.RendezVous;

public class MedecinNotificationObserver implements AppointmentObserver {
    @Override
    public void update(RendezVous rendezVous, String action) {
        String message = "Medecin " + rendezVous.getMedecin().getNom()
                + " notifie: rendez-vous " + action + " avec " + rendezVous.getPatient().getNomComplet();
        DatabaseConnection.getInstance().getNotifications().add(message);
    }
}
