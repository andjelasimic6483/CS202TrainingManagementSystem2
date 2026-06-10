package com.example.cs202trainingmanagementsystem2.controller;

import com.example.cs202trainingmanagementsystem2.dao.ClientDao;
import com.example.cs202trainingmanagementsystem2.model.Client;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controller for the client management screen.
 */
public class ClientController {

    @FXML private TableView<Client> clientTable;
    @FXML private TableColumn<Client, Integer> colClientId;
    @FXML private TableColumn<Client, String> colFirstName;
    @FXML private TableColumn<Client, String> colLastName;
    @FXML private TableColumn<Client, String> colEmail;
    @FXML private TableColumn<Client, String> colPhone;
    @FXML private TableColumn<Client, String> colGoal;

    @FXML private TextField tfFirstName;
    @FXML private TextField tfLastName;
    @FXML private TextField tfEmail;
    @FXML private TextField tfPhone;
    @FXML private TextField tfGoal;
    @FXML private Label messageLabel;

    private final ClientDao clientDao = new ClientDao();
    private ObservableList<Client> clientList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colClientId.setCellValueFactory(new PropertyValueFactory<>("clientId"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colGoal.setCellValueFactory(new PropertyValueFactory<>("goal"));
        loadClients();
    }

    private void loadClients() {
        clientList.setAll(clientDao.getAllClients());
        clientTable.setItems(clientList);
    }

    @FXML
    public void handleAdd() {
        String firstName = tfFirstName.getText();
        String lastName = tfLastName.getText();
        String email = tfEmail.getText();
        String phone = tfPhone.getText();
        String goal = tfGoal.getText();

        if (firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty()) {
            messageLabel.setText("First name, last name and phone are required!");
            return;
        }
        clientDao.addClient(new Client(0, firstName, lastName, email, phone, goal));
        messageLabel.setText("Client added successfully!");
        tfFirstName.clear(); tfLastName.clear();
        tfEmail.clear(); tfPhone.clear(); tfGoal.clear();
        loadClients();
    }

    @FXML
    public void handleDelete() {
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select a client first!");
            return;
        }
        clientDao.deleteClient(selected.getClientId());
        messageLabel.setText("Client deleted!");
        loadClients();
    }

    @FXML
    public void handleRefresh() {
        loadClients();
        messageLabel.setText("Refreshed!");
    }
}