package com.example.cs202trainingmanagementsystem2.model;

/**
 * Represents a trainer in the training management system.
 */
public class Trainer {

    private int trainerId;
    private String specialization;
    private int experienceYears;

    public Trainer() {}

    public Trainer(int trainerId, String specialization, int experienceYears) {
        this.trainerId = trainerId;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }

    public int getTrainerId() { return trainerId; }
    public void setTrainerId(int trainerId) { this.trainerId = trainerId; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
}