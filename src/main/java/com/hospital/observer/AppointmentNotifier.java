package com.hospital.observer;

import java.util.ArrayList;
import java.util.List;

import com.hospital.model.RendezVous;

public class AppointmentNotifier {
    private final List<AppointmentObserver> observers = new ArrayList<AppointmentObserver>();

    public void addObserver(AppointmentObserver observer) {
        observers.add(observer);
    }

    // Observer : previent tous les abonnes lorsqu'un rendez-vous change.
    public void notifyObservers(RendezVous rendezVous, String action) {
        for (AppointmentObserver observer : observers) {
            observer.update(rendezVous, action);
        }
    }
}
