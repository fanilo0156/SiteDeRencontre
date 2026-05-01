package com.rencontre.dao;

import com.rencontre.config.DBConnection;
import com.rencontre.model.Preference;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreferenceDAO {

    public Preference findByUserId(int userId) {
        String sql = "SELECT * FROM preferences WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Preference preference = new Preference();

                    preference.setId(rs.getInt("id"));
                    preference.setUserId(rs.getInt("user_id"));
                    preference.setGenreRecherche(rs.getString("genre_recherche"));
                    preference.setAgeMin(rs.getInt("age_min"));
                    preference.setAgeMax(rs.getInt("age_max"));
                    preference.setRegionPreferee(rs.getString("region_preferee"));
                    preference.setVillePreferee(rs.getString("ville_preferee"));

                    return preference;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean existsByUserId(int userId) {
        String sql = "SELECT id FROM preferences WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean create(Preference preference) {
        String sql = "INSERT INTO preferences (user_id, genre_recherche, age_min, age_max, region_preferee, ville_preferee) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, preference.getUserId());
            ps.setString(2, preference.getGenreRecherche());
            ps.setInt(3, preference.getAgeMin());
            ps.setInt(4, preference.getAgeMax());
            ps.setString(5, preference.getRegionPreferee());
            ps.setString(6, preference.getVillePreferee());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(Preference preference) {
        String sql = "UPDATE preferences SET genre_recherche = ?, age_min = ?, age_max = ?, region_preferee = ?, ville_preferee = ? WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, preference.getGenreRecherche());
            ps.setInt(2, preference.getAgeMin());
            ps.setInt(3, preference.getAgeMax());
            ps.setString(4, preference.getRegionPreferee());
            ps.setString(5, preference.getVillePreferee());
            ps.setInt(6, preference.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean saveOrUpdate(Preference preference) {
        if (existsByUserId(preference.getUserId())) {
            return update(preference);
        } else {
            return create(preference);
        }
    }
}