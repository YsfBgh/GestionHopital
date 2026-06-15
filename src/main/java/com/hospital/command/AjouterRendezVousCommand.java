package com.hospital.command;

import com.hospital.dao.FactureDAO;
import com.hospital.dao.RendezVousDAO;
import com.hospital.model.Facture;
import com.hospital.model.RendezVous;
import com.hospital.observer.AppointmentNotifier;

public class AjouterRendezVousCommand implements HospitalCommand {
    private final RendezVousDAO rendezVousDAO;
    private final FactureDAO factureDAO;
    private final AppointmentNotifier notifier;
    private final RendezVous rendezVous;
    private final Facture facture;

    public AjouterRendezVousCommand(RendezVousDAO rendezVousDAO, FactureDAO factureDAO,
            AppointmentNotifier notifier, RendezVous rendezVous, Facture facture) {
        this.rendezVousDAO = rendezVousDAO;
        this.factureDAO = factureDAO;
        this.notifier = notifier;
        this.rendezVous = rendezVous;
        this.facture = facture;
    }

    @Override
    public void execute() {
        // Command : encapsule l'action d'ajout d'un rendez-vous.
        rendezVousDAO.save(rendezVous);
        factureDAO.save(facture);
        notifier.notifyObservers(rendezVous, "ajoute");
    }
}
