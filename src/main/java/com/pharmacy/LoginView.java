package com.pharmacy;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    private final Stage stage;

    public LoginView(Stage stage) {
        this.stage = stage;
    }

    public void show() {

        Label heading = new Label("Pharmacy Login");
        heading.setStyle(
            "-fx-font-size: 26px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1E3A5F;"
        );

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        usernameField.setMaxWidth(280);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setMaxWidth(280);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(280);

        Label message = new Label();

        loginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isBlank() || password.isBlank()) {
                message.setText(
                    "Please enter username and password."
                );
            } else {
                message.setText(
                    "Login interface is working!"
                );
            }
        });

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
            heading,
            usernameField,
            passwordField,
            loginButton,
            message
        );

        Scene scene = new Scene(layout, 600, 400);

        stage.setTitle("Pharmacy Management System - Login");
        stage.setScene(scene);
        stage.show();
    }
}
