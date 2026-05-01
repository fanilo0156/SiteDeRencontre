package com.rencontre.model;

import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;

public class User {
    private int id;
    private String nom;
    private String email;
    private String password;
    private String genre;
    private Date dateNaissance;
    private String region;
    private String ville;
    private String statut;

    public User() {}

    public User(String nom, String email, String password, String genre, Date dateNaissance, String region, String ville) {
        this.nom = nom;
        this.email = email;
        this.password = password;
        this.genre = genre;
        this.dateNaissance = dateNaissance;
        this.region = region;
        this.ville = ville;
        this.statut = "disponible";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Date getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(Date dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public int getAge() {
        if (dateNaissance == null) {
            return 0;
        }

        LocalDate birthDate = dateNaissance.toLocalDate();
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}

