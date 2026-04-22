package com.passwordmanager.ui;

import com.passwordmanager.dao.PasswordDAO;
import com.passwordmanager.model.PasswordEntry;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainUI extends Application {

    private TableView<PasswordEntry> table;
    private ObservableList<PasswordEntry> data;
    private PasswordDAO dao = new PasswordDAO();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Password Manager");

        // Таблица
        table = new TableView<>();
        TableColumn<PasswordEntry, String> siteCol = new TableColumn<>("Site");
        siteCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getSite()));

        TableColumn<PasswordEntry, String> userCol = new TableColumn<>("Username");
        userCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getUsername()));

        TableColumn<PasswordEntry, String> passCol = new TableColumn<>("Password");
        passCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPassword()));

        table.getColumns().addAll(siteCol, userCol, passCol);

        // Зареждане на данни
        loadData();

        // Форма за добавяне
        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setHgap(10);
        form.setVgap(10);

        TextField siteField = new TextField();
        siteField.setPromptText("Site");
        TextField userField = new TextField();
        userField.setPromptText("Username");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        Button addButton = new Button("Add");
        addButton.setOnAction(e -> {
            String site = siteField.getText();
            String username = userField.getText();
            String password = passField.getText();

            if (!site.isEmpty() && !username.isEmpty() && !password.isEmpty()) {
                PasswordEntry entry = new PasswordEntry(site, username, password);
                dao.addPassword(entry);
                loadData();
                siteField.clear();
                userField.clear();
                passField.clear();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please fill all fields!", ButtonType.OK);
                alert.showAndWait();
            }
        });

        form.add(new Label("Site:"), 0, 0);
        form.add(siteField, 1, 0);
        form.add(new Label("Username:"), 0, 1);
        form.add(userField, 1, 1);
        form.add(new Label("Password:"), 0, 2);
        form.add(passField, 1, 2);
        form.add(addButton, 1, 3);

        VBox layout = new VBox(10, table, form);
        layout.setPadding(new Insets(10));

        Scene scene = new Scene(layout, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadData() {
        data = FXCollections.observableArrayList(dao.getAllPasswords());
        table.setItems(data);
    }
}