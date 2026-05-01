package com.rencontre.model;

public class MatchResult {
    private User user;
    private int score;

    public MatchResult() {}

    public MatchResult(User user, int score) {
        this.user = user;
        this.score = score;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}