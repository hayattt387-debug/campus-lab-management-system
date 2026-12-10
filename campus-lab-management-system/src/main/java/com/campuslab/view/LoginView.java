
package com.campuslab.view;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class LoginView extends VBox {

    public LoginView() {

        // Main container
        setAlignment(Pos.CENTER);
        setPadding(new Insets(40));
        setSpacing(20);
        setStyle("-fx-background-color: #F1F5F9;");

        // Application title
        Label title = new Label("CAMPUS LAB");
        title.setStyle(
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1E3A8A;"
        );

        Label subtitle = new Label(
            "Laboratory Management System"
        );
        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #64748B;"
        );

        // Login card
        VBox card = new VBox(15);
        card.setMaxWidth(380);
        card.setPadding(new Insets(35));
        card.setAlignment(Pos.CENTER);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #E2E8F0;" +
            "-fx-border-radius: 12;"
        );

        Label welcome = new Label("Welcome Back!");
        welcome.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;"
        );

        Label instruction = new Label(
            "Sign in to access your account"
        );

        // Input fields
        Label usernameLabel = new Label("Username");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");

        Label passwordLabel = new Label("Password");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");

        // Login button
        Button loginButton = new Button("Sign In");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setPrefHeight(42);
        loginButton.setStyle(
            "-fx-background-color: #1E40AF;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 7;"
        );

        loginButton.setOnAction(event -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText(
                    "Please enter your username and password."
                );
                alert.showAndWait();

            } else {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Login");
                alert.setHeaderText("Login interface is working!");
                alert.setContentText(
                    "Database authentication will be implemented later."
                );
                alert.showAndWait();
            }
        });

        // Add components to card
        card.getChildren().addAll(
            welcome,
            instruction,
            usernameLabel,
            usernameField,
            passwordLabel,
            passwordField,
            loginButton
        );

        // Add everything to main container
        getChildren().addAll(
            title,
            subtitle,
            card
        );
    }
}

