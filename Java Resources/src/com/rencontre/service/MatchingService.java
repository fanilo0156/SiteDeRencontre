package com.rencontre.service;

import com.rencontre.model.User;
import com.rencontre.model.Preference;

import java.util.List;

public class MatchingService {

    public int calculerScore(User currentUser, User candidate, Preference preference,
                             List<Integer> currentUserInterestIds,
                             List<Integer> candidateInterestIds) {

        int score = 0;

        if (currentUser == null || candidate == null || preference == null) {
            return 0;
        }

        // 1. Genre recherché : 25 points
        String genreRecherche = preference.getGenreRecherche();

        if (genreRecherche != null) {
            if ("Tous".equalsIgnoreCase(genreRecherche)) {
                score += 25;
            } else if (candidate.getGenre() != null 
                    && genreRecherche.equalsIgnoreCase(candidate.getGenre())) {
                score += 25;
            }
        }

        // 2. Âge compatible : 20 points
        int candidateAge = candidate.getAge();

        if (candidateAge >= preference.getAgeMin() && candidateAge <= preference.getAgeMax()) {
            score += 20;
        }

        // 3. Région compatible : 20 points
        String regionPreferee = preference.getRegionPreferee();

        if (regionPreferee != null && !regionPreferee.trim().isEmpty()) {
            if (candidate.getRegion() != null 
                    && regionPreferee.trim().equalsIgnoreCase(candidate.getRegion().trim())) {
                score += 20;
            }
        } else {
            // Raha tsy nametra région ilay user, omena points partiel
            score += 10;
        }

        // 4. Ville compatible : 10 points
        String villePreferee = preference.getVillePreferee();

        if (villePreferee != null && !villePreferee.trim().isEmpty()) {
            if (candidate.getVille() != null 
                    && villePreferee.trim().equalsIgnoreCase(candidate.getVille().trim())) {
                score += 10;
            }
        } else {
            // Raha tsy nametra ville ilay user, omena points partiel
            score += 5;
        }

        // 5. Centres d’intérêt communs : 25 points
        int interestScore = calculerScoreInterets(currentUserInterestIds, candidateInterestIds);
        score += interestScore;

        if (score > 100) {
            score = 100;
        }

        return score;
    }

    private int calculerScoreInterets(List<Integer> userInterests, List<Integer> candidateInterests) {
        if (userInterests == null || candidateInterests == null 
                || userInterests.isEmpty() || candidateInterests.isEmpty()) {
            return 0;
        }

        int commonCount = 0;

        for (Integer interestId : userInterests) {
            if (candidateInterests.contains(interestId)) {
                commonCount++;
            }
        }

        int maxPossible = userInterests.size();

        if (maxPossible == 0) {
            return 0;
        }

        double ratio = (double) commonCount / maxPossible;

        return (int) Math.round(ratio * 25);
    }

    public java.util.List<com.rencontre.model.MatchResult> genererSuggestions(
            User currentUser,
            Preference preference,
            java.util.List<User> candidates,
            com.rencontre.dao.InterestDAO interestDAO) {

        java.util.List<com.rencontre.model.MatchResult> results = new java.util.ArrayList<>();

        if (currentUser == null || preference == null || candidates == null) {
            return results;
        }

        java.util.List<Integer> currentUserInterestIds =
                interestDAO.findInterestIdsByUserId(currentUser.getId());

        for (User candidate : candidates) {
            java.util.List<Integer> candidateInterestIds =
                    interestDAO.findInterestIdsByUserId(candidate.getId());

            int score = calculerScore(
                    currentUser,
                    candidate,
                    preference,
                    currentUserInterestIds,
                    candidateInterestIds
            );

            if (score > 0) {
                results.add(new com.rencontre.model.MatchResult(candidate, score));
            }
        }

        results.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));

        return results;
    }
}