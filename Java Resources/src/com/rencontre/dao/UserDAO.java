package com.rencontre.dao;

import com.rencontre.config.DBConnection;
import com.rencontre.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public boolean emailExists(String email) {
        String sql = "SELECT id FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean register(User user) {
        String sql = "INSERT INTO users (nom, email, password, genre, date_naissance, region, ville, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getNom());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getGenre());
            ps.setDate(5, user.getDateNaissance());
            ps.setString(6, user.getRegion());
            ps.setString(7, user.getVille());
            ps.setString(8, "disponible");

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public User login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setNom(rs.getString("nom"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    user.setGenre(rs.getString("genre"));
                    user.setDateNaissance(rs.getDate("date_naissance"));
                    user.setRegion(rs.getString("region"));
                    user.setVille(rs.getString("ville"));
                    user.setStatut(rs.getString("statut"));

                    return user;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public User findById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setNom(rs.getString("nom"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    user.setGenre(rs.getString("genre"));
                    user.setDateNaissance(rs.getDate("date_naissance"));
                    user.setRegion(rs.getString("region"));
                    user.setVille(rs.getString("ville"));
                    user.setStatut(rs.getString("statut"));

                    return user;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateProfile(User user) {
        String sql = "UPDATE users SET nom = ?, genre = ?, date_naissance = ?, region = ?, ville = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getNom());
            ps.setString(2, user.getGenre());
            ps.setDate(3, user.getDateNaissance());
            ps.setString(4, user.getRegion());
            ps.setString(5, user.getVille());
            ps.setInt(6, user.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<User> findAllExceptCurrentUser(int currentUserId) {
        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users WHERE id <> ? AND statut = 'disponible'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, currentUserId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setNom(rs.getString("nom"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    user.setGenre(rs.getString("genre"));
                    user.setDateNaissance(rs.getDate("date_naissance"));
                    user.setRegion(rs.getString("region"));
                    user.setVille(rs.getString("ville"));
                    user.setStatut(rs.getString("statut"));

                    users.add(user);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
}

