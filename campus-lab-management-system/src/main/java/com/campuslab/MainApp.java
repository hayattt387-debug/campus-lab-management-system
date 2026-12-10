
package com.campuslab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Campus Lab Management System");
        Label message = new Label("Welcome to our application!");

        VBox layout = new VBox(20);
        layout.getChildren().addAll(title, message);

        Scene scene = new Scene(layout, 800, 500);

        stage.setTitle("Campus Lab Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
