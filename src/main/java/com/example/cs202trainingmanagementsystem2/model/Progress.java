package com.example.cs202trainingmanagementsystem2.model;

import java.time.LocalDate;

/**
 * Represents a client's progress record in the training management system.
 */
public class Progress {

    private int progressId;
    private int clientId;
    private LocalDate date;
    private String weight;
    private String bodyFatPercentage;
    private String note;

    public Progress() {}

    public Progress(int progressId, int clientId, LocalDate date,
                    String weight, String bodyFatPercentage, String note) {
        this.progressId = progressId;
        this.clientId = clientId;
        this.date = date;
        this.weight = weight;
        this.bodyFatPercentage = bodyFatPercentage;
        this.note = note;
    }

    public int getProgressId() { return progressId; }
    public void setProgressId(int progressId) { this.progressId = progressId; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getWeight() { return weight; }
    public void setWeight(String weight) { this.weight = weight; }

    public String getBodyFatPercentage() { return bodyFatPercentage; }
    public void setBodyFatPercentage(String bodyFatPercentage) {
        this.bodyFatPercentage = bodyFatPercentage;
    }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}