module com.example.cs202trainingmanagementsystem2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires org.junit.jupiter.api;
    requires org.jsoup;

    opens com.example.cs202trainingmanagementsystem2 to javafx.fxml;
    opens com.example.cs202trainingmanagementsystem2.model to javafx.fxml;
    opens com.example.cs202trainingmanagementsystem2.controller to javafx.fxml;

    exports com.example.cs202trainingmanagementsystem2;
    exports com.example.cs202trainingmanagementsystem2.model;
    exports com.example.cs202trainingmanagementsystem2.controller;
    exports com.example.cs202trainingmanagementsystem2.dao;
    exports com.example.cs202trainingmanagementsystem2.util;
}