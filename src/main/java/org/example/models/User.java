package org.example.models;

public class User {
    private String nom;
    private String prenom;
    private String grade;
    private String email;
    private String password;

    public User() {
    }

    public User(String nom, String prenom, String grade, String email, String password) {
        this.nom = nom;
        this.prenom = prenom;
        this.grade = grade;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
