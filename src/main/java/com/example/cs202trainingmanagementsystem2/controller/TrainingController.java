package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.TrainingDao;
import com.example.cs202trainingmanagementsystem2.model.Training;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

/**
 * Controller for the training management screen.
 */
public class TrainingController {

    @FXML private TableView<Training> trainingTable;
    @FXML private TableColumn<Training, Integer> colTrainingId;
    @FXML private TableColumn<Training, Integer> colClientId;
    @FXML private TableColumn<Training, Integer> colTrainerId;
    @FXML private TableColumn<Training, LocalDate> colDate;
    @FXML private TableColumn<Training, Integer> colDuration;
    @FXML private TableColumn<Training, String> colIntensity;

    @FXML private TextField tfClientId;
    @FXML private TextField tfTrainerId;
    @FXML private DatePicker dpDate;
    @FXML private TextField tfDuration;
    @FXML private TextField tfIntensity;
    @FXML private Label messageLabel;

    private final TrainingDao trainingDao = new TrainingDao();
    private ObservableList<Training> trainingList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colTrainingId.setCellValueFactory(new PropertyValueFactory<>("trainingId"));
        colClientId.setCellValueFactory(new PropertyValueFactory<>("clientId"));
        colTrainerId.setCellValueFactory(new PropertyValueFactory<>("trainerId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
        colIntensity.setCellValueFactory(new PropertyValueFactory<>("intensity"));
        loadTrainings();
    }

    private void loadTrainings() {
        trainingList.setAll(trainingDao.getAllTrainings());
        trainingTable.setItems(trainingList);
    }

    @FXML
    public void handleAdd() {
        String clientIdStr = tfClientId.getText();
        String trainerIdStr = tfTrainerId.getText();
        String durationStr = tfDuration.getText();
        String intensity = tfIntensity.getText();
        LocalDate date = dpDate.getValue();

        if (clientIdStr.isEmpty() || trainerIdStr.isEmpty() ||
                durationStr.isEmpty() || date == null) {
            messageLabel.setText("Client ID, Trainer ID, Date and Duration are required!");
            return;
        }

        try {
            Training t = new Training(
                    0,
                    Integer.parseInt(clientIdStr),
                    Integer.parseInt(trainerIdStr),
                    0, date,
                    Integer.parseInt(durationStr),
                    intensity
            );
            trainingDao.addTraining(t);
            messageLabel.setText("Training added!");
            tfClientId.clear(); tfTrainerId.clear();
            tfDuration.clear(); tfIntensity.clear();
            dpDate.setValue(null);
            loadTrainings();
        } catch (NumberFormatException e) {
            messageLabel.setText("Client ID, Trainer ID and Duration must be numbers!");
        }
    }

    @FXML
    public void handleDelete() {
        Training selected = trainingTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a training first!");
            return;
        }
        trainingDao.deleteTraining(selected.getTrainingId());
        messageLabel.setText("Training deleted!");
        loadTrainings();
    }

    @FXML
    public void handleRefresh() {
        loadTrainings();
        messageLabel.setText("Refreshed!");
    }
}