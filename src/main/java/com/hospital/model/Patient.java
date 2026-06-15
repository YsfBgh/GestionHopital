package com.hospital.model;

public class Patient {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private int age;
    private String adresse;

    public Patient(int id, String nom, String prenom, String email, String telephone, int age, String adresse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.age = age;
        this.adresse = adresse;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public int getAge() {
        return age;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }
}
