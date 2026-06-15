package com.hospital.facade;

import com.hospital.command.AjouterRendezVousCommand;
import com.hospital.command.AnnulerRendezVousCommand;
import com.hospital.command.HospitalCommand;
import com.hospital.config.DatabaseConnection;
import com.hospital.dao.FactureDAO;
import com.hospital.dao.MedecinDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.dao.RendezVousDAO;
import com.hospital.dao.UtilisateurDAO;
import com.hospital.dao.impl.InMemoryFactureDAO;
import com.hospital.dao.impl.InMemoryMedecinDAO;
import com.hospital.dao.impl.InMemoryPatientDAO;
import com.hospital.dao.impl.InMemoryRendezVousDAO;
import com.hospital.dao.impl.InMemoryUtilisateurDAO;
import com.hospital.factory.UserFactoryProvider;
import com.hospital.model.Facture;
import com.hospital.model.Medecin;
import com.hospital.model.Patient;
import com.hospital.model.RendezVous;
import com.hospital.model.Utilisateur;
import com.hospital.observer.AppointmentNotifier;
import com.hospital.observer.MedecinNotificationObserver;
import com.hospital.observer.PatientNotificationObserver;
import com.hospital.payment.PaymentStrategyFactory;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class HospitalServiceFacade {
    private static final HospitalServiceFacade INSTANCE = new HospitalServiceFacade();

    private final DatabaseConnection database = DatabaseConnection.getInstance();
    private final PatientDAO patientDAO = new InMemoryPatientDAO();
    private final MedecinDAO medecinDAO = new InMemoryMedecinDAO();
    private final RendezVousDAO rendezVousDAO = new InMemoryRendezVousDAO();
    private final FactureDAO factureDAO = new InMemoryFactureDAO();
    private final UtilisateurDAO utilisateurDAO = new InMemoryUtilisateurDAO();
    private final AppointmentNotifier notifier = new AppointmentNotifier();

    private HospitalServiceFacade() {
        notifier.addObserver(new PatientNotificationObserver());
        notifier.addObserver(new MedecinNotificationObserver());
    }

    public static HospitalServiceFacade getInstance() {
        return INSTANCE;
    }

    public List<Patient> listerPatients() {
        return patientDAO.findAll();
    }

    public List<Medecin> listerMedecins() {
        return medecinDAO.findAll();
    }

    public List<RendezVous> listerRendezVous() {
        return rendezVousDAO.findAll();
    }

    public List<Facture> listerFactures() {
        return factureDAO.findAll();
    }

    public List<Utilisateur> listerUtilisateurs() {
        return utilisateurDAO.findAll();
    }

    public List<String> listerNotifications() {
        return database.getNotifications();
    }

    public Patient ajouterPatient(String nom, String prenom, String email, String telephone, int age, String adresse) {
        Patient patient = new Patient(database.nextPatientId(), nom, prenom, email, telephone, age, adresse);
        patientDAO.save(patient);
        return patient;
    }

    public Utilisateur creerUtilisateur(String role, String nom, String email, String login, String detail) {
        Utilisateur utilisateur = UserFactoryProvider.getFactory(role)
                .createUser(database.nextUtilisateurId(), nom, email, login, detail);
        utilisateurDAO.save(utilisateur);
        if (utilisateur instanceof Medecin) {
            medecinDAO.save((Medecin) utilisateur);
        }
        return utilisateur;
    }

    public Utilisateur inscrireUtilisateur(String role, String nom, String email, String login, String password, String detail) {
        Utilisateur utilisateur = creerUtilisateur(role, nom, email, login, detail);
        utilisateur.setPassword(password);
        return utilisateur;
    }

    public Utilisateur authentifier(String login, String password) {
        for (Utilisateur utilisateur : utilisateurDAO.findAll()) {
            if (utilisateur.getLogin().equals(login) && utilisateur.getPassword().equals(password)) {
                return utilisateur;
            }
        }
        return null;
    }

    public Facture ajouterFacture(int patientId, int rendezVousId, BigDecimal montant) {
        Patient patient = patientDAO.findById(patientId);
        if (patient == null) {
            throw new IllegalArgumentException("Patient introuvable");
        }
        RendezVous rendezVous = rendezVousId > 0 ? rendezVousDAO.findById(rendezVousId) : null;
        Facture facture = new Facture(database.nextFactureId(), patient, rendezVous, montant);
        factureDAO.save(facture);
        return facture;
    }

    public RendezVous ajouterRendezVous(int patientId, int medecinId, LocalDateTime dateHeure,
            String motif, BigDecimal montant) {
        Patient patient = patientDAO.findById(patientId);
        Medecin medecin = medecinDAO.findById(medecinId);
        if (patient == null || medecin == null) {
            throw new IllegalArgumentException("Patient ou medecin introuvable");
        }

        RendezVous rendezVous = new RendezVous(database.nextRendezVousId(), patient, medecin, dateHeure, motif);
        Facture facture = new Facture(database.nextFactureId(), patient, rendezVous, montant);

        HospitalCommand command = new AjouterRendezVousCommand(rendezVousDAO, factureDAO, notifier, rendezVous, facture);
        command.execute();
        return rendezVous;
    }

    public void annulerRendezVous(int rendezVousId) {
        RendezVous rendezVous = rendezVousDAO.findById(rendezVousId);
        if (rendezVous == null) {
            throw new IllegalArgumentException("Rendez-vous introuvable");
        }
        HospitalCommand command = new AnnulerRendezVousCommand(rendezVousDAO, notifier, rendezVous);
        command.execute();
    }

    public String payerFacture(int factureId, String modePaiement) {
        Facture facture = factureDAO.findById(factureId);
        if (facture == null) {
            throw new IllegalArgumentException("Facture introuvable");
        }
        return PaymentStrategyFactory.getStrategy(modePaiement).payer(facture);
    }
}
