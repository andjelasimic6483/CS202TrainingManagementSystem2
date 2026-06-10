package com.example.cs202trainingmanagementsystem2.model;

/**
 * Represents a client in the training management system.
 */
public class Client {

    private int clientId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String goal;

    public Client() {}

    public Client(int clientId, String firstName, String lastName,
                  String email, String phone, String goal) {
        this.clientId = clientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.goal = goal;
    }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
}