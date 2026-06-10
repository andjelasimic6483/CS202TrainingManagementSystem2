package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.ProgressDao;
import com.example.cs202trainingmanagementsystem2.model.Progress;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

/**
 * Controller for progress tracking screen.
 */
public class ProgressController {

    @FXML private TableView<Progress> progressTable;
    @FXML private TableColumn<Progress, Integer> colProgressId;
    @FXML private TableColumn<Progress, Integer> colClientId;
    @FXML private TableColumn<Progress, LocalDate> colDate;
    @FXML private TableColumn<Progress, String> colWeight;
    @FXML private TableColumn<Progress, String> colBodyFat;
    @FXML private TableColumn<Progress, String> colNote;

    @FXML private TextField tfClientId;
    @FXML private DatePicker dpDate;
    @FXML private TextField tfWeight;
    @FXML private TextField tfBodyFat;
    @FXML private TextField tfNote;
    @FXML private Label messageLabel;

    private final ProgressDao progressDao = new ProgressDao();
    private ObservableList<Progress> progressList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colProgressId.setCellValueFactory(new PropertyValueFactory<>("progressId"));
        colClientId.setCellValueFactory(new PropertyValueFactory<>("clientId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colWeight.setCellValueFactory(new PropertyValueFactory<>("weight"));
        colBodyFat.setCellValueFactory(new PropertyValueFactory<>("bodyFatPercentage"));
        colNote.setCellValueFactory(new PropertyValueFactory<>("note"));
        loadProgress();
    }

    private void loadProgress() {
        progressList.setAll(progressDao.getAllProgress());
        progressTable.setItems(progressList);
    }

    @FXML
    public void handleAdd() {
        String clientIdStr = tfClientId.getText();
        String weight = tfWeight.getText();
        String bodyFat = tfBodyFat.getText();
        String note = tfNote.getText();
        LocalDate date = dpDate.getValue();

        if (clientIdStr.isEmpty() || date == null || weight.isEmpty()) {
            messageLabel.setText("Client ID, Date and Weight are required!");
            return;
        }
        try {
            Progress p = new Progress(
                    0,
                    Integer.parseInt(clientIdStr),
                    date, weight, bodyFat, note
            );
            progressDao.addProgress(p);
            messageLabel.setText("Progress added!");
            tfClientId.clear(); tfWeight.clear();
            tfBodyFat.clear(); tfNote.clear();
            dpDate.setValue(null);
            loadProgress();
        } catch (NumberFormatException e) {
            messageLabel.setText("Client ID must be a number!");
        }
    }

    @FXML
    public void handleDelete() {
        Progress selected = progressTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a record first!");
            return;
        }
        progressDao.deleteProgress(selected.getProgressId());
        messageLabel.setText("Record deleted!");
        loadProgress();
    }

    @FXML
    public void handleRefresh() {
        loadProgress();
        messageLabel.setText("Refreshed!");
    }
}