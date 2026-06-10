package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.StatisticsDao;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller for the statistics screen.
 */
public class StatisticsController {

    @FXML private Label lblTotalClients;
    @FXML private Label lblActiveClients;
    @FXML private Label lblTotalTrainings;
    @FXML private Label lblAvgDuration;
    @FXML private Label lblTotalPlans;

    private final StatisticsDao statsDao = new StatisticsDao();

    /**
     * Initializes and loads all statistics.
     */
    @FXML
    public void initialize() {
        loadStatistics();
    }

    /**
     * Loads statistics from the database.
     */
    @FXML
    public void loadStatistics() {
        lblTotalClients.setText(String.valueOf(statsDao.getTotalClientsCount()));
        lblActiveClients.setText(String.valueOf(statsDao.getActiveClientsCount()));
        lblTotalTrainings.setText(String.valueOf(statsDao.getTotalTrainingsCount()));
        lblAvgDuration.setText(String.format("%.1f min", statsDao.getAverageTrainingDuration()));
        lblTotalPlans.setText(String.valueOf(statsDao.getTotalPlansCount()));
    }
}