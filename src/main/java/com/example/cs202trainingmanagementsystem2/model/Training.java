package com.example.cs202trainingmanagementsystem2.model;

import java.time.LocalDate;

/**
 * Represents a training session in the training management system.
 */
public class Training {

    private int trainingId;
    private int clientId;
    private int trainerId;
    private int scheduleId;
    private LocalDate date;
    private int duration;
    private String intensity;

    public Training() {}

    public Training(int trainingId, int clientId, int trainerId,
                    int scheduleId, LocalDate date, int duration, String intensity) {
        this.trainingId = trainingId;
        this.clientId = clientId;
        this.trainerId = trainerId;
        this.scheduleId = scheduleId;
        this.date = date;
        this.duration = duration;
        this.intensity = intensity;
    }

    public int getTrainingId() { return trainingId; }
    public void setTrainingId(int trainingId) { this.trainingId = trainingId; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public int getTrainerId() { return trainerId; }
    public void setTrainerId(int trainerId) { this.trainerId = trainerId; }

    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getIntensity() { return intensity; }
    public void setIntensity(String intensity) { this.intensity = intensity; }
}