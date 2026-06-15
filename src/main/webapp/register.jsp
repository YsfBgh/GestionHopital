<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - Gestion Hopital</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/app.css">
</head>
<body class="auth-body">
    <main class="auth-layout">
        <section class="auth-visual">
            <img src="<%= request.getContextPath() %>/assets/img/hospital-hero.png" alt="Accueil hopital">
            <div>
                <p class="eyebrow">Nouveau compte</p>
                <h1>Creer un utilisateur</h1>
                <p>Le type choisi est cree par Factory Method : admin, medecin ou receptionniste.</p>
            </div>
        </section>
        <section class="auth-card">
            <a class="brand-line dark" href="<%= request.getContextPath() %>/">
                <span class="brand-mark">GH</span>
                <strong>Gestion Hopital</strong>
            </a>
            <h2>Register</h2>
            <form action="<%= request.getContextPath() %>/register" method="post" class="stack-form">
                <label>Role
                    <select name="role" required>
                        <option value="RECEPTIONNISTE">Receptionniste</option>
                        <option value="MEDECIN">Medecin</option>
                        <option value="ADMIN">Admin</option>
                    </select>
                </label>
                <label>Nom complet
                    <input name="nom" required>
                </label>
                <label>Email
                    <input name="email" type="email">
                </label>
                <label>Login
                    <input name="login" required>
                </label>
                <label>Mot de passe
                    <input name="password" type="password" required>
                </label>
                <label>Specialite si medecin
                    <input name="detail" placeholder="Cardiologie">
                </label>
                <button type="submit">Creer le compte</button>
            </form>
            <p class="auth-switch">Deja inscrit ? <a href="<%= request.getContextPath() %>/login">Se connecter</a></p>
        </section>
    </main>
</body>
</html>
