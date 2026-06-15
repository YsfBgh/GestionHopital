package com.hospital.command;

import com.hospital.dao.RendezVousDAO;
import com.hospital.model.RendezVous;
import com.hospital.observer.AppointmentNotifier;

public class AnnulerRendezVousCommand implements HospitalCommand {
    private final RendezVousDAO rendezVousDAO;
    private final AppointmentNotifier notifier;
    private final RendezVous rendezVous;

    public AnnulerRendezVousCommand(RendezVousDAO rendezVousDAO, AppointmentNotifier notifier, RendezVous rendezVous) {
        this.rendezVousDAO = rendezVousDAO;
        this.notifier = notifier;
        this.rendezVous = rendezVous;
    }

    @Override
    public void execute() {
        // Command : encapsule l'action d'annulation.
        rendezVous.annuler();
        rendezVousDAO.update(rendezVous);
        notifier.notifyObservers(rendezVous, "annule");
    }
}
