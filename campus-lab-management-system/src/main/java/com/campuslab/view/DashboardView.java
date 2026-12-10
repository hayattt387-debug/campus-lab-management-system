
package com.campuslab.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class DashboardView extends BorderPane {

    private Label heading;
    private VBox content;
    private Runnable onLogout;

    public DashboardView(Runnable logoutAction) {

        this.onLogout = logoutAction;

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

        heading = new Label("Dashboard Overview");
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

        // Main content area
        content = new VBox(20);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #F1F5F9;");

        setLeft(sidebar);
        setTop(header);
        setCenter(content);

        // Sidebar navigation
        overview.setOnAction(e -> showOverview());

      laboratories.setOnAction(e -> {
    heading.setText("Laboratories");
    content.getChildren().clear();
    content.getChildren().add(new LaboratoryView());
});

        

        equipment.setOnAction(e ->
            showPage("Equipment",
                "Manage laboratory equipment here.")
        );

        bookings.setOnAction(e ->
            showPage("Bookings",
                "View and manage laboratory bookings here.")
        );

        users.setOnAction(e ->
            showPage("Users",
                "Manage system users here.")
        );

        logout.setOnAction(e -> {
            if (onLogout != null) {
                onLogout.run();
            }
        });

        // Show overview when dashboard opens
        showOverview();
    }

    private void showOverview() {

        heading.setText("Dashboard Overview");
        content.getChildren().clear();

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
    }

    private void showPage(String title, String description) {

        heading.setText(title);
        content.getChildren().clear();

        Label pageTitle = new Label(title);
        pageTitle.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;"
        );

        Label message = new Label(description);
        message.setStyle("-fx-font-size: 15px;");

        Label emptyMessage = new Label(
            "No records available yet."
        );
        emptyMessage.setStyle(
            "-fx-text-fill: #64748B;" +
            "-fx-font-size: 14px;"
        );

        VBox panel = new VBox(15);
        panel.setPadding(new Insets(25));
        panel.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;"
        );

        panel.getChildren().addAll(message, emptyMessage);

        content.getChildren().addAll(pageTitle, panel);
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
