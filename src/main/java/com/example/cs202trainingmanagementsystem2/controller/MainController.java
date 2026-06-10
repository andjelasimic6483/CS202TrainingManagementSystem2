package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.UserDao;
import com.example.cs202trainingmanagementsystem2.model.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller for the main dashboard screen.
 */
public class MainController {

    @FXML private TableView<User> userTable;
    @FXML private TableColumn<User, Integer> colId;
    @FXML private TableColumn<User, String> colUsername;
    @FXML private TableColumn<User, String> colRole;
    @FXML private TableColumn<User, String> colFirstName;
    @FXML private TableColumn<User, String> colLastName;
    @FXML private TableColumn<User, String> colEmail;

    @FXML private TextField tfUsername;
    @FXML private TextField tfPassword;
    @FXML private TextField tfFirstName;
    @FXML private TextField tfLastName;
    @FXML private TextField tfEmail;
    @FXML private TextField tfRole;
    @FXML private Label messageLabel;

    private final UserDao userDao = new UserDao();
    private ObservableList<User> userList = FXCollections.observableArrayList();

    /**
     * Initializes the table with data from database.
     */
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        loadUsers();
    }

    /**
     * Loads all users from database into the table.
     */
    private void loadUsers() {
        userList.setAll(userDao.getAllUsers());
        userTable.setItems(userList);
    }

    /**
     * Handles adding a new user.
     */
    @FXML
    public void handleAdd() {
        String username = tfUsername.getText();
        String password = tfPassword.getText();
        String firstName = tfFirstName.getText();
        String lastName = tfLastName.getText();
        String email = tfEmail.getText();
        String role = tfRole.getText();

        if (username.isEmpty() || password.isEmpty() || email.isEmpty()) {
            messageLabel.setText("Username, password and email are required!");
            return;
        }

        User user = new User(0, username, password, role, firstName, lastName, email);
        userDao.addUser(user);
        messageLabel.setText("User added successfully!");
        clearFields();
        loadUsers();
    }

    /**
     * Handles deleting selected user.
     */
    @FXML
    public void handleDelete() {
        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Please select a user to delete!");
            return;
        }
        userDao.deleteUser(selected.getUserId());
        messageLabel.setText("User deleted!");
        loadUsers();
    }

    /**
     * Handles refreshing the table.
     */
    @FXML
    public void handleRefresh() {
        loadUsers();
        messageLabel.setText("Refreshed!");
    }

    private void clearFields() {
        tfUsername.clear();
        tfPassword.clear();
        tfFirstName.clear();
        tfLastName.clear();
        tfEmail.clear();
        tfRole.clear();
    }

    /**
     * Opens the client management screen.
     */
    @FXML
    public void openClients() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cs202trainingmanagementsystem2/client-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 600, 500);
            Stage stage = new Stage();
            stage.setTitle("Client Management");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            messageLabel.setText("Error opening clients!");
            e.printStackTrace();
        }
    }
    @FXML
    public void openTrainings() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cs202trainingmanagementsystem2/training-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 750, 550);
            Stage stage = new Stage();
            stage.setTitle("Training Management");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            messageLabel.setText("Error opening trainings!");
            e.printStackTrace();
        }
    }
    @FXML
    public void openTrainingPlans() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cs202trainingmanagementsystem2/trainingplan-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 750, 580);
            Stage stage = new Stage();
            stage.setTitle("Training Plans");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            messageLabel.setText("Error opening training plans!");
            e.printStackTrace();
        }
    }
    @FXML
    public void openProgress() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cs202trainingmanagementsystem2/progress-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 750, 550);
            Stage stage = new Stage();
            stage.setTitle("Progress Tracking");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            messageLabel.setText("Error opening progress!");
            e.printStackTrace();
        }
    }
    @FXML
    public void openFitnessTips() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cs202trainingmanagementsystem2/fitnesstips-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 600, 500);
            Stage stage = new Stage();
            stage.setTitle("Fitness Tips");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            messageLabel.setText("Error opening fitness tips!");
            e.printStackTrace();
        }
    }
    @FXML
    public void openStatistics() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cs202trainingmanagementsystem2/statistics-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 510, 550);
            Stage stage = new Stage();
            stage.setTitle("Statistics");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            messageLabel.setText("Error opening statistics!");
            e.printStackTrace();
        }
    }
}