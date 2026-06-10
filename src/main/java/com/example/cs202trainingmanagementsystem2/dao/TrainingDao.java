package com.example.cs202trainingmanagementsystem2.dao;

import com.example.cs202trainingmanagementsystem2.model.Training;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for Training CRUD operations.
 */
public class TrainingDao {

    /**
     * Retrieves all trainings from the database.
     * @return list of all trainings
     */
    public List<Training> getAllTrainings() {
        List<Training> list = new ArrayList<>();
        String sql = "SELECT * FROM training";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Training t = new Training(
                        rs.getInt("TRAININGID"),
                        rs.getInt("CLIENTID"),
                        rs.getInt("TRAINERID"),
                        rs.getInt("SCHEDULEID"),
                        rs.getDate("DATE") != null ?
                                rs.getDate("DATE").toLocalDate() : null,
                        rs.getInt("DURATION"),
                        rs.getString("INTENSITY")
                );
                list.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching trainings: " + e.getMessage());
        }
        return list;
    }

    /**
     * Inserts a new training into the database.
     * @param t the training to insert
     */
    public void addTraining(Training t) {
        String sql = "INSERT INTO training (CLIENTID, TRAINERID, DATE, DURATION, INTENSITY) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, t.getClientId());
            ps.setInt(2, t.getTrainerId());
            ps.setDate(3, Date.valueOf(t.getDate()));
            ps.setInt(4, t.getDuration());
            ps.setString(5, t.getIntensity());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding training: " + e.getMessage());
        }
    }

    /**
     * Deletes a training by ID.
     * @param trainingId the ID to delete
     */
    public void deleteTraining(int trainingId) {
        String sql = "DELETE FROM training WHERE TRAININGID=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, trainingId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting training: " + e.getMessage());
        }
    }
}