package com.hospital.observer;

import com.hospital.config.DatabaseConnection;
import com.hospital.model.RendezVous;

public class PatientNotificationObserver implements AppointmentObserver {
    @Override
    public void update(RendezVous rendezVous, String action) {
        String message = "Patient " + rendezVous.getPatient().getNomComplet()
                + " notifie: rendez-vous " + action + " le " + rendezVous.getDateHeureAffichee();
        DatabaseConnection.getInstance().getNotifications().add(message);
    }
}
