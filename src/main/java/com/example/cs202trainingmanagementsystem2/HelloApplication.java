package com.example.cs202trainingmanagementsystem2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Main entry point for the Training Management System application.
 */
public class HelloApplication extends Application {

    /**
     * Starts the JavaFX application and loads the login screen.
     * @param stage the primary stage
     * @throws IOException if FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("login-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 400, 350);
        scene.getStylesheets().add(
                HelloApplication.class.getResource("style.css").toExternalForm()
        );
        stage.setTitle("Training Management System");
        stage.setScene(scene);
        stage.show();
    }
}