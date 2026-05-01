package com.rencontre.dao;

import com.rencontre.config.DBConnection;
import com.rencontre.model.Interest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InterestDAO {

    public List<Interest> findAll() {
        List<Interest> interests = new ArrayList<>();
        String sql = "SELECT * FROM interests ORDER BY nom ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Interest interest = new Interest();
                interest.setId(rs.getInt("id"));
                interest.setNom(rs.getString("nom"));
                interests.add(interest);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return interests;
    }

    public List<Integer> findInterestIdsByUserId(int userId) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT interest_id FROM user_interests WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getInt("interest_id"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ids;
    }

    public boolean updateUserInterests(int userId, String[] interestIds) {
        String deleteSql = "DELETE FROM user_interests WHERE user_id = ?";
        String insertSql = "INSERT INTO user_interests (user_id, interest_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement deletePs = conn.prepareStatement(deleteSql)) {
                deletePs.setInt(1, userId);
                deletePs.executeUpdate();
            }

            if (interestIds != null) {
                try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
                    for (String idStr : interestIds) {
                        insertPs.setInt(1, userId);
                        insertPs.setInt(2, Integer.parseInt(idStr));
                        insertPs.addBatch();
                    }
                    insertPs.executeBatch();
                }
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Integer findIdByName(String nom) {
        String sql = "SELECT id FROM interests WHERE LOWER(nom) = LOWER(?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nom.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public int createInterest(String nom) {
        String sql = "INSERT INTO interests (nom) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nom.trim());

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    public boolean updateUserInterestsWithCustom(int userId, String[] selectedInterestIds, String customInterests) {
        String deleteSql = "DELETE FROM user_interests WHERE user_id = ?";
        String insertSql = "INSERT INTO user_interests (user_id, interest_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement deletePs = conn.prepareStatement(deleteSql)) {
                deletePs.setInt(1, userId);
                deletePs.executeUpdate();
            }

            try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {

                if (selectedInterestIds != null) {
                    for (String idStr : selectedInterestIds) {
                        insertPs.setInt(1, userId);
                        insertPs.setInt(2, Integer.parseInt(idStr));
                        insertPs.addBatch();
                    }
                }

                if (customInterests != null && !customInterests.trim().isEmpty()) {
                    String[] customList = customInterests.split(",");

                    for (String custom : customList) {
                        String nom = custom.trim();

                        if (!nom.isEmpty()) {
                            Integer existingId = findIdByName(nom);

                            int interestId;
                            if (existingId != null) {
                                interestId = existingId;
                            } else {
                                interestId = createInterest(nom);
                            }

                            if (interestId > 0) {
                                insertPs.setInt(1, userId);
                                insertPs.setInt(2, interestId);
                                insertPs.addBatch();
                            }
                        }
                    }
                }

                insertPs.executeBatch();
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}