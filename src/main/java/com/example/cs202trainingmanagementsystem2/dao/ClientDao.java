package com.example.cs202trainingmanagementsystem2.dao;

import com.example.cs202trainingmanagementsystem2.model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class for Client CRUD operations.
 */
public class ClientDao {

    /**
     * Retrieves all clients from the database.
     * @return list of all clients
     */
    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Client c = new Client(
                        rs.getInt("CLIENTID"),
                        rs.getString("FIRSTNAME"),
                        rs.getString("LASTNAME"),
                        rs.getString("EMAIL"),
                        rs.getString("PHONE"),
                        rs.getString("GOAL")
                );
                clients.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching clients: " + e.getMessage());
        }
        return clients;
    }

    /**
     * Inserts a new client into the database.
     * @param client the client to insert
     */
    public void addClient(Client client) {
        String sql = "INSERT INTO client (FIRSTNAME, LASTNAME, EMAIL, PHONE, GOAL) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, client.getFirstName());
            ps.setString(2, client.getLastName());
            ps.setString(3, client.getEmail());
            ps.setString(4, client.getPhone());
            ps.setString(5, client.getGoal());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding client: " + e.getMessage());
        }
    }

    /**
     * Deletes a client by ID.
     * @param clientId the ID of the client to delete
     */
    public void deleteClient(int clientId) {
        String sql = "DELETE FROM client WHERE CLIENTID=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, clientId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting client: " + e.getMessage());
        }
    }
}