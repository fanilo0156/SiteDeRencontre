package com.rencontre.dao;

import com.rencontre.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MatchDAO {

    public boolean requestExists(int senderId, int receiverId) {
        String sql = "SELECT id FROM matches WHERE " +
                "(sender_id = ? AND receiver_id = ?) " +
                "OR (sender_id = ? AND receiver_id = ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);
            ps.setInt(3, receiverId);
            ps.setInt(4, senderId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean createPendingRequest(int senderId, int receiverId, int score) {
        String sql = "INSERT INTO matches (sender_id, receiver_id, score, statut) VALUES (?, ?, ?, 'pending')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);
            ps.setInt(3, score);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}