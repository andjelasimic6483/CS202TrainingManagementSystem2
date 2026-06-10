package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.TrainingPlanDao;
import com.example.cs202trainingmanagementsystem2.model.TrainingPlan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

/**
 * Controller for training plan management screen.
 */
public class TrainingPlanController {

    @FXML private TableView<TrainingPlan> planTable;
    @FXML private TableColumn<TrainingPlan, Integer> colPlanId;
    @FXML private TableColumn<TrainingPlan, Integer> colTrainerId;
    @FXML private TableColumn<TrainingPlan, Integer> colClientId;
    @FXML private TableColumn<TrainingPlan, String> colName;
    @FXML private TableColumn<TrainingPlan, String> colGoals;
    @FXML private TableColumn<TrainingPlan, LocalDate> colCreatedDate;

    @FXML private TextField tfTrainerId;
    @FXML private TextField tfClientId;
    @FXML private TextField tfName;
    @FXML private TextField tfGoals;
    @FXML private TextField tfDescription;
    @FXML private DatePicker dpCreatedDate;
    @FXML private Label messageLabel;

    private final TrainingPlanDao planDao = new TrainingPlanDao();
    private ObservableList<TrainingPlan> planList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colPlanId.setCellValueFactory(new PropertyValueFactory<>("planId"));
        colTrainerId.setCellValueFactory(new PropertyValueFactory<>("trainerId"));
        colClientId.setCellValueFactory(new PropertyValueFactory<>("clientId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colGoals.setCellValueFactory(new PropertyValueFactory<>("goals"));
        colCreatedDate.setCellValueFactory(new PropertyValueFactory<>("createdDate"));
        loadPlans();
    }

    private void loadPlans() {
        planList.setAll(planDao.getAllPlans());
        planTable.setItems(planList);
    }

    @FXML
    public void handleAdd() {
        String trainerIdStr = tfTrainerId.getText();
        String clientIdStr = tfClientId.getText();
        String name = tfName.getText();
        String goals = tfGoals.getText();
        String desc = tfDescription.getText();
        LocalDate date = dpCreatedDate.getValue();

        if (trainerIdStr.isEmpty() || clientIdStr.isEmpty() ||
                name.isEmpty() || date == null) {
            messageLabel.setText("Trainer ID, Client ID, Name and Date are required!");
            return;
        }
        try {
            TrainingPlan plan = new TrainingPlan(
                    0,
                    Integer.parseInt(trainerIdStr),
                    Integer.parseInt(clientIdStr),
                    desc, goals, name, date
            );
            planDao.addPlan(plan);
            messageLabel.setText("Plan added!");
            tfTrainerId.clear(); tfClientId.clear();
            tfName.clear(); tfGoals.clear();
            tfDescription.clear(); dpCreatedDate.setValue(null);
            loadPlans();
        } catch (NumberFormatException e) {
            messageLabel.setText("Trainer ID and Client ID must be numbers!");
        }
    }

    @FXML
    public void handleDelete() {
        TrainingPlan selected = planTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a plan first!");
            return;
        }
        planDao.deletePlan(selected.getPlanId());
        messageLabel.setText("Plan deleted!");
        loadPlans();
    }

    @FXML
    public void handleRefresh() {
        loadPlans();
        messageLabel.setText("Refreshed!");
    }
}