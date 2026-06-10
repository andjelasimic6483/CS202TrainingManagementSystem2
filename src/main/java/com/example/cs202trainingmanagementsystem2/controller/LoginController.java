package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.UserDao;
import com.example.cs202trainingmanagementsystem2.model.User;
import com.example.cs202trainingmanagementsystem2.util.ValidationUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Controller for the login screen.
 */
public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private final UserDao userDao = new UserDao();

    /**
     * Handles login button click.
     * Validates input and checks credentials against the database.
     */
    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (!ValidationUtil.isNotEmpty(username) || !ValidationUtil.isNotEmpty(password)) {
            messageLabel.setText("Username and password are required!");
            return;
        }

        if (!ValidationUtil.isValidPassword(password)) {
            messageLabel.setText("Password must be at least 4 characters!");
            return;
        }

        User user = userDao.login(username, password);

        if (user != null) {
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/example/cs202trainingmanagementsystem2/main-view.fxml")
                );
                Scene scene = new Scene(loader.load(), 800, 600);
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Dashboard");
            } catch (IOException e) {
                messageLabel.setText("Error loading dashboard!");
                e.printStackTrace();
            }
        } else {
            messageLabel.setText("Invalid username or password!");
        }
    }
}