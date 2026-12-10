
package com.campuslab.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class LaboratoryView extends BorderPane {

    public LaboratoryView() {

        // Page heading
        Label title = new Label("Laboratories");
        title.setStyle(
            "-fx-font-size: 26px;" +
            "-fx-font-weight: bold;"
        );

        Label subtitle = new Label(
            "Manage campus laboratories"
        );

        VBox heading = new VBox(8, title, subtitle);

        // Add button
        Button addButton = new Button("+ Add Laboratory");
        addButton.setStyle(
            "-fx-background-color: #1E40AF;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 18;" +
            "-fx-background-radius: 6;"
        );

        addButton.setOnAction(e -> showAddLaboratoryForm());

        HBox topSection = new HBox(heading, addButton);
        topSection.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(heading, Priority.ALWAYS);

        // Search field
        TextField searchField = new TextField();
        searchField.setPromptText("Search laboratories...");
        searchField.setPrefWidth(300);

        HBox searchSection = new HBox(searchField);
        searchSection.setPadding(new Insets(20, 0, 15, 0));

        // Table columns
        TableView<String[]> table = new TableView<>();

        TableColumn<String[], String> idColumn =
            new TableColumn<>("ID");

        TableColumn<String[], String> nameColumn =
            new TableColumn<>("Laboratory Name");

        TableColumn<String[], String> locationColumn =
            new TableColumn<>("Location");

        TableColumn<String[], String> capacityColumn =
            new TableColumn<>("Capacity");

        TableColumn<String[], String> statusColumn =
            new TableColumn<>("Status");

        idColumn.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(
                data.getValue()[0]
            )
        );

        nameColumn.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(
                data.getValue()[1]
            )
        );

        locationColumn.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(
                data.getValue()[2]
            )
        );

        capacityColumn.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(
                data.getValue()[3]
            )
        );

        statusColumn.setCellValueFactory(data ->
            new javafx.beans.property.SimpleStringProperty(
                data.getValue()[4]
            )
        );

        table.getColumns().addAll(
            idColumn, nameColumn, locationColumn,
            capacityColumn, statusColumn
        );

        // Main layout
        VBox mainContent = new VBox(
            15, topSection, searchSection, table
        );

        mainContent.setPadding(new Insets(25));
        mainContent.setStyle("-fx-background-color: #F1F5F9;");

        setCenter(mainContent);
    }

    // Add Laboratory Form
    private void showAddLaboratoryForm() {

        Dialog<String[]> dialog = new Dialog<>();

        dialog.setTitle("Add Laboratory");
        dialog.setHeaderText("Register a New Laboratory");

        ButtonType saveButton = new ButtonType(
            "Save", ButtonBar.ButtonData.OK_DONE
        );

        dialog.getDialogPane().getButtonTypes().addAll(
            saveButton, ButtonType.CANCEL
        );

        TextField nameField = new TextField();
        nameField.setPromptText("Enter laboratory name");

        TextField locationField = new TextField();
        locationField.setPromptText("Enter location");

        TextField capacityField = new TextField();
        capacityField.setPromptText("Enter capacity");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Available", "Maintenance");
        statusBox.setValue("Available");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Laboratory Name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Location:"), 0, 1);
        grid.add(locationField, 1, 1);

        grid.add(new Label("Capacity:"), 0, 2);
        grid.add(capacityField, 1, 2);

        grid.add(new Label("Status:"), 0, 3);
        grid.add(statusBox, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button == saveButton) {
                return new String[] {
                    nameField.getText(),
                    locationField.getText(),
                    capacityField.getText(),
                    statusBox.getValue()
                };
            }
            return null;
        });

        dialog.showAndWait().ifPresent(data -> {
            System.out.println("Laboratory: " + data[0]);
        });
    }
}
