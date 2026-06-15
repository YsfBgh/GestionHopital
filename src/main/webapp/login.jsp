<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Gestion Hopital</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/app.css">
</head>
<body class="auth-body">
    <main class="auth-layout">
        <section class="auth-visual">
            <img src="<%= request.getContextPath() %>/assets/img/hospital-hero.png" alt="Equipe hospitaliere">
            <div>
                <p class="eyebrow">Acces securise</p>
                <h1>Bienvenue dans Gestion Hopital</h1>
                <p>Connecte-toi pour acceder au dashboard, aux factures et aux utilisateurs.</p>
            </div>
        </section>
        <section class="auth-card">
            <a class="brand-line dark" href="<%= request.getContextPath() %>/">
                <span class="brand-mark">GH</span>
                <strong>Gestion Hopital</strong>
            </a>
            <h2>Login</h2>
            <p class="muted">Demo : login <strong>admin</strong>, mot de passe <strong>admin</strong>.</p>
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert error"><%= request.getAttribute("error") %></div>
            <% } %>
            <form action="<%= request.getContextPath() %>/login" method="post" class="stack-form">
                <label>Login
                    <input name="login" placeholder="admin" required>
                </label>
                <label>Mot de passe
                    <input name="password" type="password" placeholder="admin" required>
                </label>
                <button type="submit">Se connecter</button>
            </form>
            <p class="auth-switch">Pas encore de compte ? <a href="<%= request.getContextPath() %>/register">Creer un compte</a></p>
        </section>
    </main>
</body>
</html>
