<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.hospital.model.Patient"%>
<%@ page import="com.hospital.model.Medecin"%>
<%@ page import="com.hospital.model.RendezVous"%>
<%@ page import="com.hospital.model.Facture"%>
<%@ page import="com.hospital.model.Utilisateur"%>
<%
@SuppressWarnings("unchecked")
List<Patient> patients = (List<Patient>) request.getAttribute("patients");
@SuppressWarnings("unchecked")
List<Medecin> medecins = (List<Medecin>) request.getAttribute("medecins");
@SuppressWarnings("unchecked")
List<RendezVous> rendezVous = (List<RendezVous>) request.getAttribute("rendezVous");
@SuppressWarnings("unchecked")
List<Facture> factures = (List<Facture>) request.getAttribute("factures");
@SuppressWarnings("unchecked")
List<Utilisateur> utilisateurs = (List<Utilisateur>) request.getAttribute("utilisateurs");
@SuppressWarnings("unchecked")
List<String> notifications = (List<String>) request.getAttribute("notifications");
Utilisateur currentUser = (Utilisateur) session.getAttribute("currentUser");
String message = (String) session.getAttribute("message");
String error = (String) session.getAttribute("error");
session.removeAttribute("message");
session.removeAttribute("error");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Gestion Hopital</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/app.css">
</head>
<body>
    <aside class="sidebar">
        <a class="brand" href="<%= request.getContextPath() %>/">
            <span class="brand-mark">GH</span>
            <div>
                <strong>Gestion Hopital</strong>
                <small>JEE Design Patterns</small>
            </div>
        </a>
        <nav>
            <a href="#patients">Patients</a>
            <a href="#rendezvous">Rendez-vous</a>
            <a href="#factures">Factures</a>
            <a href="#utilisateurs">Utilisateurs</a>
        </nav>
        <form action="<%= request.getContextPath() %>/logout" method="post" class="logout-form">
            <button class="logout-button" type="submit">Logout</button>
        </form>
    </aside>

    <main class="page">
        <header class="dashboard-hero">
            <div>
                <p class="eyebrow">Dashboard</p>
                <h1>Bonjour <%= currentUser.getNom() %></h1>
                <p>Role : <strong><%= currentUser.getRole() %></strong>. Toutes les operations passent par la facade metier.</p>
            </div>
            <div class="hero-chip">Session active</div>
        </header>

        <% if (message != null) { %>
            <div class="alert success"><%= message %></div>
        <% } %>
        <% if (error != null) { %>
            <div class="alert error"><%= error %></div>
        <% } %>

        <section class="metrics">
            <div class="metric"><span>Patients</span><strong><%= patients.size() %></strong></div>
            <div class="metric"><span>Medecins</span><strong><%= medecins.size() %></strong></div>
            <div class="metric"><span>Rendez-vous</span><strong><%= rendezVous.size() %></strong></div>
            <div class="metric"><span>Factures</span><strong><%= factures.size() %></strong></div>
        </section>

        <section class="grid two-columns">
            <div class="panel" id="patients">
                <div class="panel-heading">
                    <h2>Nouveau patient</h2>
                    <span>Builder</span>
                </div>
                <form action="<%= request.getContextPath() %>/patients" method="post" class="form-grid">
                    <input name="prenom" placeholder="Prenom" required>
                    <input name="nom" placeholder="Nom" required>
                    <input name="email" type="email" placeholder="Email">
                    <input name="telephone" placeholder="Telephone">
                    <input name="age" type="number" min="0" placeholder="Age" required>
                    <input name="adresse" placeholder="Adresse">
                    <button type="submit">Ajouter patient</button>
                </form>
                <div class="mini-list">
                    <% for (Patient patient : patients) { %>
                        <span><%= patient.getNomComplet() %></span>
                    <% } %>
                </div>
            </div>

            <div class="panel">
                <div class="panel-heading">
                    <h2>Notifications</h2>
                    <span>Observer</span>
                </div>
                <div class="timeline">
                    <% if (notifications.isEmpty()) { %>
                        <p class="muted">Aucune notification pour le moment.</p>
                    <% } %>
                    <% for (String notification : notifications) { %>
                        <p><%= notification %></p>
                    <% } %>
                </div>
            </div>
        </section>

        <section class="panel" id="rendezvous">
            <div class="panel-heading">
                <h2>Planifier un rendez-vous</h2>
                <span>Command + Observer</span>
            </div>
            <form action="<%= request.getContextPath() %>/rendez-vous" method="post" class="appointment-form">
                <select name="patientId" required>
                    <% for (Patient patient : patients) { %>
                        <option value="<%= patient.getId() %>"><%= patient.getNomComplet() %></option>
                    <% } %>
                </select>
                <select name="medecinId" required>
                    <% for (Medecin medecin : medecins) { %>
                        <option value="<%= medecin.getId() %>"><%= medecin.getNom() %> - <%= medecin.getSpecialite() %></option>
                    <% } %>
                </select>
                <input name="dateHeure" type="datetime-local" required>
                <input name="motif" placeholder="Motif" required>
                <input name="montant" type="number" step="0.01" min="0" value="300.00" required>
                <button type="submit">Planifier</button>
            </form>
        </section>

        <section class="panel">
            <div class="panel-heading">
                <h2>Rendez-vous</h2>
                <span>DAO</span>
            </div>
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Patient</th>
                            <th>Medecin</th>
                            <th>Date</th>
                            <th>Motif</th>
                            <th>Statut</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (RendezVous rdv : rendezVous) { %>
                            <tr>
                                <td>#<%= rdv.getId() %></td>
                                <td><%= rdv.getPatient().getNomComplet() %></td>
                                <td><%= rdv.getMedecin().getNom() %></td>
                                <td><%= rdv.getDateHeureAffichee() %></td>
                                <td><%= rdv.getMotif() %></td>
                                <td><span class="status <%= rdv.getStatut().toLowerCase() %>"><%= rdv.getStatut() %></span></td>
                                <td>
                                    <% if (!"ANNULE".equals(rdv.getStatut())) { %>
                                        <form action="<%= request.getContextPath() %>/rendez-vous" method="post">
                                            <input type="hidden" name="action" value="cancel">
                                            <input type="hidden" name="id" value="<%= rdv.getId() %>">
                                            <button class="ghost" type="submit">Annuler</button>
                                        </form>
                                    <% } %>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </section>

        <section class="grid two-columns" id="factures">
            <div class="panel">
                <div class="panel-heading">
                    <h2>Nouvelle facture</h2>
                    <span>Builder</span>
                </div>
                <form action="<%= request.getContextPath() %>/factures" method="post" class="stack-form">
                    <label>Patient
                        <select name="patientId" required>
                            <% for (Patient patient : patients) { %>
                                <option value="<%= patient.getId() %>"><%= patient.getNomComplet() %></option>
                            <% } %>
                        </select>
                    </label>
                    <label>Rendez-vous lie
                        <select name="rendezVousId">
                            <option value="">Aucun</option>
                            <% for (RendezVous rdv : rendezVous) { %>
                                <option value="<%= rdv.getId() %>">#<%= rdv.getId() %> - <%= rdv.getDateHeureAffichee() %></option>
                            <% } %>
                        </select>
                    </label>
                    <label>Montant MAD
                        <input name="montant" type="number" step="0.01" min="0" value="250.00" required>
                    </label>
                    <button type="submit">Ajouter facture</button>
                </form>
            </div>

            <div class="panel">
                <div class="panel-heading">
                    <h2>Paiement des factures</h2>
                    <span>Strategy + Adapter</span>
                </div>
                <div class="table-wrap compact">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Patient</th>
                                <th>Montant</th>
                                <th>Statut</th>
                                <th>Paiement</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (Facture facture : factures) { %>
                                <tr>
                                    <td>#<%= facture.getId() %></td>
                                    <td><%= facture.getPatient().getNomComplet() %></td>
                                    <td><%= facture.getMontant() %> MAD</td>
                                    <td><span class="status <%= facture.getStatut().toLowerCase() %>"><%= facture.getStatut() %></span></td>
                                    <td>
                                        <% if (!"PAYEE".equals(facture.getStatut())) { %>
                                            <form action="<%= request.getContextPath() %>/paiements" method="post" class="inline-form">
                                                <input type="hidden" name="factureId" value="<%= facture.getId() %>">
                                                <select name="modePaiement">
                                                    <option value="CASH">Espece</option>
                                                    <option value="CARD">Carte</option>
                                                    <option value="INSURANCE">Assurance</option>
                                                    <option value="EXTERNAL">Ancien service</option>
                                                </select>
                                                <button type="submit">Payer</button>
                                            </form>
                                        <% } else { %>
                                            <%= facture.getModePaiement() %>
                                        <% } %>
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </section>

        <section class="grid two-columns" id="utilisateurs">
            <div class="panel">
                <div class="panel-heading">
                    <h2>Nouvel utilisateur</h2>
                    <span>Factory Method</span>
                </div>
                <form action="<%= request.getContextPath() %>/utilisateurs" method="post" class="form-grid">
                    <select name="role" required>
                        <option value="ADMIN">Admin</option>
                        <option value="MEDECIN">Medecin</option>
                        <option value="RECEPTIONNISTE">Receptionniste</option>
                    </select>
                    <input name="nom" placeholder="Nom complet" required>
                    <input name="email" type="email" placeholder="Email">
                    <input name="login" placeholder="Login" required>
                    <input name="detail" placeholder="Specialite si medecin">
                    <button type="submit">Creer utilisateur</button>
                </form>
            </div>

            <div class="panel">
                <div class="panel-heading">
                    <h2>Utilisateurs</h2>
                    <span>Roles</span>
                </div>
                <div class="user-list">
                    <% for (Utilisateur utilisateur : utilisateurs) { %>
                        <article>
                            <div>
                                <strong><%= utilisateur.getNom() %></strong>
                                <small><%= utilisateur.getEmail() %> - login: <%= utilisateur.getLogin() %></small>
                            </div>
                            <span><%= utilisateur.getRole() %></span>
                        </article>
                    <% } %>
                </div>
            </div>
        </section>
    </main>
</body>
</html>
