package com.hospital.model;

public abstract class Utilisateur {
    private int id;
    private String nom;
    private String email;
    private String login;
    private String password;

    protected Utilisateur(int id, String nom, String email, String login) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.login = login;
        this.password = login == null ? "1234" : login;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password != null && !password.trim().isEmpty()) {
            this.password = password;
        }
    }

    public abstract String getRole();
}
