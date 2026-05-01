package com.rencontre.model;

public class Preference {
    private int id;
    private int userId;
    private String genreRecherche;
    private int ageMin;
    private int ageMax;
    private String regionPreferee;
    private String villePreferee;

    public Preference() {}

    public Preference(int userId, String genreRecherche, int ageMin, int ageMax, String regionPreferee, String villePreferee) {
        this.userId = userId;
        this.genreRecherche = genreRecherche;
        this.ageMin = ageMin;
        this.ageMax = ageMax;
        this.regionPreferee = regionPreferee;
        this.villePreferee = villePreferee;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    } 

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    } 

    public String getGenreRecherche() {
        return genreRecherche;
    }

    public void setGenreRecherche(String genreRecherche) {
        this.genreRecherche = genreRecherche;
    }

    public int getAgeMin() {
        return ageMin;
    }

    public void setAgeMin(int ageMin) {
        this.ageMin = ageMin;
    }

    public int getAgeMax() {
        return ageMax;
    }

    public void setAgeMax(int ageMax) {
        this.ageMax = ageMax;
    }

    public String getRegionPreferee() {
        return regionPreferee;
    }

    public void setRegionPreferee(String regionPreferee) {
        this.regionPreferee = regionPreferee;
    }

    public String getVillePreferee() {
        return villePreferee;
    }

    public void setVillePreferee(String villePreferee) {
        this.villePreferee = villePreferee;
    }
}