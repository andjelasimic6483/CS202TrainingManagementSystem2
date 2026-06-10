package com.example.cs202trainingmanagementsystem2.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents a scheduled training session.
 */
public class Schedule {

    private int scheduleId;
    private int trainingId;
    private LocalDate date;
    private LocalTime time;
    private String status;

    public Schedule() {}

    public Schedule(int scheduleId, int trainingId,
                    LocalDate date, LocalTime time, String status) {
        this.scheduleId = scheduleId;
        this.trainingId = trainingId;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }

    public int getTrainingId() { return trainingId; }
    public void setTrainingId(int trainingId) { this.trainingId = trainingId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}