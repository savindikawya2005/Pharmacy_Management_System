package com.pharmacy;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class App extends Application {

    @Override
    public void start(Stage primaryStage) {

        Label title = new Label("Pharmacy Management System");

        title.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1E3A5F;"
        );

        Label welcome = new Label(
            "Welcome to our OOP Group Project!"
        );

        Button startButton = new Button("Enter System");

        startButton.setOnAction(event -> {
             LoginView loginView = new LoginView(primaryStage);
            loginView.show();
});

        VBox layout = new VBox(20);

        layout.getChildren().addAll(
            title,
            welcome,
            startButton
        );

        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 600, 400);

        primaryStage.setTitle("Pharmacy Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
