package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.util.FitnessTipsService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import java.util.List;

/**
 * Controller for the fitness tips screen.
 */
public class FitnessTipsController {

    @FXML private ListView<String> tipsList;
    @FXML private Label messageLabel;
    @FXML private Button btnRefresh;

    /**
     * Initializes the screen and loads tips.
     */
    @FXML
    public void initialize() {
        loadTips();
    }

    /**
     * Loads fitness tips from the internet.
     */
    @FXML
    public void loadTips() {
        messageLabel.setText("Loading tips...");
        btnRefresh.setDisable(true);
        new Thread(() -> {
            List<String> tips = FitnessTipsService.fetchFitnessTips();
            javafx.application.Platform.runLater(() -> {
                tipsList.getItems().clear();
                tipsList.getItems().addAll(tips);
                messageLabel.setText("Tips loaded! (" + tips.size() + " tips)");
                btnRefresh.setDisable(false);
            });
        }).start();
    }
}