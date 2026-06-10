package com.example.cs202trainingmanagementsystem2.dao;

import java.sql.*;

/**
 * DAO class for non-CRUD statistical operations.
 */
public class StatisticsDao {

    /**
     * Returns the total number of active clients (clients with at least one training).
     * @return number of active clients
     */
    public int getActiveClientsCount() {
        String sql = "SELECT COUNT(DISTINCT CLIENTID) FROM training";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Returns the average training duration in minutes.
     * @return average duration
     */
    public double getAverageTrainingDuration() {
        String sql = "SELECT AVG(DURATION) FROM training";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Returns the total number of completed trainings.
     * @return total training count
     */
    public int getTotalTrainingsCount() {
        String sql = "SELECT COUNT(*) FROM training";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Returns the total number of training plans created.
     * @return total plans count
     */
    public int getTotalPlansCount() {
        String sql = "SELECT COUNT(*) FROM training_plan";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Returns the total number of registered clients.
     * @return total clients count
     */
    public int getTotalClientsCount() {
        String sql = "SELECT COUNT(*) FROM client";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return 0;
    }
}