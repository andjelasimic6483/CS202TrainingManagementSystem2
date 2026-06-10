package com.example.cs202trainingmanagementsystem2.model;

import java.time.LocalDate;

/**
 * Represents a training plan created by a trainer for a client.
 */
public class TrainingPlan {

    private int planId;
    private int trainerId;
    private int clientId;
    private String description;
    private String goals;
    private String name;
    private LocalDate createdDate;

    public TrainingPlan() {}

    public TrainingPlan(int planId, int trainerId, int clientId,
                        String description, String goals,
                        String name, LocalDate createdDate) {
        this.planId = planId;
        this.trainerId = trainerId;
        this.clientId = clientId;
        this.description = description;
        this.goals = goals;
        this.name = name;
        this.createdDate = createdDate;
    }

    public int getPlanId() { return planId; }
    public void setPlanId(int planId) { this.planId = planId; }

    public int getTrainerId() { return trainerId; }
    public void setTrainerId(int trainerId) { this.trainerId = trainerId; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getGoals() { return goals; }
    public void setGoals(String goals) { this.goals = goals; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
}