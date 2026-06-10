package com.example.cs202trainingmanagementsystem2.dao;

import com.example.cs202trainingmanagementsystem2.model.Progress;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for Progress CRUD operations.
 */
public class ProgressDao {

    /**
     * Retrieves all progress records from the database.
     * @return list of progress records
     */
    public List<Progress> getAllProgress() {
        List<Progress> list = new ArrayList<>();
        String sql = "SELECT * FROM progress";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Progress p = new Progress(
                        rs.getInt("PROGRESSID"),
                        rs.getInt("CLIENTID"),
                        rs.getDate("DATE") != null ?
                                rs.getDate("DATE").toLocalDate() : null,
                        rs.getString("WEIGHT"),
                        rs.getString("BODYFATPERCENTAGE"),
                        rs.getString("NOTE")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching progress: " + e.getMessage());
        }
        return list;
    }

    /**
     * Inserts a new progress record.
     * @param p the progress record to insert
     */
    public void addProgress(Progress p) {
        String sql = "INSERT INTO progress (CLIENTID, DATE, WEIGHT, BODYFATPERCENTAGE, NOTE) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getClientId());
            ps.setDate(2, Date.valueOf(p.getDate()));
            ps.setString(3, p.getWeight());
            ps.setString(4, p.getBodyFatPercentage());
            ps.setString(5, p.getNote());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding progress: " + e.getMessage());
        }
    }

    /**
     * Deletes a progress record by ID.
     * @param progressId the ID to delete
     */
    public void deleteProgress(int progressId) {
        String sql = "DELETE FROM progress WHERE PROGRESSID=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, progressId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting progress: " + e.getMessage());
        }
    }
}