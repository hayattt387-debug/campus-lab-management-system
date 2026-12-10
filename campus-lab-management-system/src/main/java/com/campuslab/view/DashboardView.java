
package com.campuslab.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class DashboardView extends BorderPane {

    public DashboardView() {

        // Sidebar
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(25));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #172554;");

        Label logo = new Label("CAMPUS LAB");
        logo.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;"
        );

        Button overview = createButton("Overview");
        Button laboratories = createButton("Laboratories");
        Button equipment = createButton("Equipment");
        Button bookings = createButton("Bookings");
        Button users = createButton("Users");
        Button logout = createButton("Logout");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        sidebar.getChildren().addAll(
            logo, overview, laboratories,
            equipment, bookings, users,
            spacer, logout
        );

        // Header
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: white;");

        Label heading = new Label("Dashboard Overview");
        heading.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;"
        );

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Label admin = new Label("Administrator");

        header.getChildren().addAll(
            heading, headerSpacer, admin
        );

        // Main content
        VBox content = new VBox(20);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #F1F5F9;");

        Label welcome = new Label("Welcome to Campus Lab!");
        welcome.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;"
        );

        HBox cards = new HBox(15);

        cards.getChildren().addAll(
            createCard("Laboratories", "0"),
            createCard("Equipment", "0"),
            createCard("Bookings", "0"),
            createCard("Users", "0")
        );

        content.getChildren().addAll(welcome, cards);

        setLeft(sidebar);
        setTop(header);
        setCenter(content);
    }

    private Button createButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 12;"
        );
        return button;
    }

    private VBox createCard(String title, String value) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(20));
        card.setPrefWidth(160);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;"
        );

        Label name = new Label(title);
        Label number = new Label(value);

        number.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1E40AF;"
        );

        card.getChildren().addAll(name, number);
        return card;
    }
}
