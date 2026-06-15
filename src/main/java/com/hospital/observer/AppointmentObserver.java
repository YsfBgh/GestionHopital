package com.hospital.observer;

import com.hospital.model.RendezVous;

public interface AppointmentObserver {
    void update(RendezVous rendezVous, String action);
}
