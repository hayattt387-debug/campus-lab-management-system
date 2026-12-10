
package com.campuslab;

import com.campuslab.view.LoginView;
import com.campuslab.view.DashboardView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        LoginView loginView = new LoginView();

        Scene scene = new Scene(loginView, 900, 600);
        loginView.setOnLoginSuccess(() -> {

    DashboardView dashboard = new DashboardView(() -> {
        scene.setRoot(loginView);
    });

    scene.setRoot(dashboard);
});

        // Switch to dashboard after successful login
       
        stage.setTitle("Campus Lab Management System");
        stage.setMinWidth(700);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
