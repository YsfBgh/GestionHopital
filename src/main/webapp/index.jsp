<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion Hopital - Accueil</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/app.css">
</head>
<body class="home-body">
    <header class="site-header">
        <a class="brand-line" href="<%= request.getContextPath() %>/">
            <span class="brand-mark">GH</span>
            <strong>Gestion Hopital</strong>
        </a>
        <nav class="site-nav">
            <a href="#services">Services</a>
            <a href="<%= request.getContextPath() %>/login">Login</a>
            <a class="nav-cta" href="<%= request.getContextPath() %>/register">Register</a>
        </nav>
    </header>

    <main>
        <section class="hero">
            <img src="<%= request.getContextPath() %>/assets/img/hospital-hero.png" alt="Accueil hospitalier moderne">
            <div class="hero-overlay">
                <p class="eyebrow">Application JEE</p>
                <h1>Gestion simple des patients, rendez-vous et factures</h1>
                <p class="hero-copy">Une interface claire pour expliquer les design patterns et manipuler les operations principales d'un hopital.</p>
                <div class="hero-actions">
                    <a class="button-link" href="<%= request.getContextPath() %>/login">Se connecter</a>
                    <a class="button-link secondary" href="<%= request.getContextPath() %>/register">Creer un compte</a>
                </div>
            </div>
        </section>

        <section class="home-section" id="services">
            <div class="section-title">
                <p class="eyebrow">Modules</p>
                <h2>Tout le parcours hospitalier</h2>
            </div>
            <div class="feature-grid">
                <article>
                    <span>01</span>
                    <h3>Patients</h3>
                    <p>Ajout rapide des informations patient avec un objet construit proprement par Builder.</p>
                </article>
                <article>
                    <span>02</span>
                    <h3>Rendez-vous</h3>
                    <p>Planification, annulation et notifications automatiques pour le medecin et le patient.</p>
                </article>
                <article>
                    <span>03</span>
                    <h3>Factures</h3>
                    <p>Creation et paiement par espece, carte, assurance ou ancien service adapte.</p>
                </article>
                <article>
                    <span>04</span>
                    <h3>Utilisateurs</h3>
                    <p>Creation d'admins, medecins et receptionnistes avec Factory Method.</p>
                </article>
            </div>
        </section>
    </main>
</body>
</html>
