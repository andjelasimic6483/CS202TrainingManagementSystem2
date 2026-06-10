package com.example.cs202trainingmanagementsystem2.dao;

import com.example.cs202trainingmanagementsystem2.model.TrainingPlan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for TrainingPlan CRUD operations.
 */
public class TrainingPlanDao {

    /**
     * Retrieves all training plans from the database.
     * @return list of training plans
     */
    public List<TrainingPlan> getAllPlans() {
        List<TrainingPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM training_plan";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                TrainingPlan p = new TrainingPlan(
                        rs.getInt("PLANID"),
                        rs.getInt("TRAINERID"),
                        rs.getInt("CLIENTID"),
                        rs.getString("DESCRIPION"),
                        rs.getString("GOALS"),
                        rs.getString("NAME"),
                        rs.getDate("CREATEDDATE") != null ?
                                rs.getDate("CREATEDDATE").toLocalDate() : null
                );
                list.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching plans: " + e.getMessage());
        }
        return list;
    }

    /**
     * Inserts a new training plan.
     * @param plan the plan to insert
     */
    public void addPlan(TrainingPlan plan) {
        String sql = "INSERT INTO training_plan (TRAINERID, CLIENTID, DESCRIPION, GOALS, NAME, CREATEDDATE) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, plan.getTrainerId());
            ps.setInt(2, plan.getClientId());
            ps.setString(3, plan.getDescription());
            ps.setString(4, plan.getGoals());
            ps.setString(5, plan.getName());
            ps.setDate(6, Date.valueOf(plan.getCreatedDate()));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding plan: " + e.getMessage());
        }
    }

    /**
     * Deletes a training plan by ID.
     * @param planId the ID to delete
     */
    public void deletePlan(int planId) {
        String sql = "DELETE FROM training_plan WHERE PLANID=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, planId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting plan: " + e.getMessage());
        }
    }
}