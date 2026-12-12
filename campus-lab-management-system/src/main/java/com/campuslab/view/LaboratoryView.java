
package com.campuslab.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.event.ActionEvent;

public class LaboratoryView extends BorderPane {

    // Main data storage
    private final ObservableList<String[]> laboratoryData =
            FXCollections.observableArrayList();

    private TableView<String[]> table = new TableView<>();

    private int nextId = 1;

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

        // Edit button
        Button editButton = new Button("Edit Selected");
        editButton.setOnAction(e -> editLaboratory());

        // Delete button
        Button deleteButton = new Button("Delete Selected");
        deleteButton.setStyle(
            "-fx-background-color: #DC2626;" +
            "-fx-text-fill: white;" +
            "-fx-padding: 10 18;" +
            "-fx-background-radius: 6;"
        );

        deleteButton.setOnAction(e -> deleteLaboratory());

        // Top section
        HBox buttons = new HBox(
            10, editButton, deleteButton, addButton
        );

        HBox topSection = new HBox(heading, buttons);
        topSection.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(heading, Priority.ALWAYS);

        // Search field
        TextField searchField = new TextField();
        searchField.setPromptText("Search laboratories...");
        searchField.setPrefWidth(300);

        HBox searchSection = new HBox(searchField);
        searchSection.setPadding(new Insets(20, 0, 15, 0));

        // Table columns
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

        table.getColumns().add(idColumn);
        table.getColumns().add(nameColumn);
        table.getColumns().add(locationColumn);
        table.getColumns().add(capacityColumn);
        table.getColumns().add(statusColumn);

        // Search functionality
        FilteredList<String[]> filteredData =
            new FilteredList<>(laboratoryData, p -> true);

        searchField.textProperty().addListener(
            (observable, oldValue, newValue) -> {

                String keyword = newValue == null
                    ? ""
                    : newValue.trim().toLowerCase();

                filteredData.setPredicate(laboratory ->
                    keyword.isEmpty()
                    || laboratory[0].toLowerCase().contains(keyword)
                    || laboratory[1].toLowerCase().contains(keyword)
                    || laboratory[2].toLowerCase().contains(keyword)
                    || laboratory[3].toLowerCase().contains(keyword)
                    || laboratory[4].toLowerCase().contains(keyword)
                );
            }
        );

        // Display filtered data
        table.setItems(filteredData);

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

        // Validate before saving
        dialog.getDialogPane().lookupButton(saveButton)
            .addEventFilter(ActionEvent.ACTION, event -> {

                if (nameField.getText().trim().isEmpty()
                        || locationField.getText().trim().isEmpty()
                        || capacityField.getText().trim().isEmpty()) {

                    new Alert(
                        Alert.AlertType.WARNING,
                        "Please fill in all fields!"
                    ).showAndWait();

                    event.consume();
                    return;
                }

                try {
                    int capacity = Integer.parseInt(
                        capacityField.getText().trim()
                    );

                    if (capacity <= 0) {
                        throw new NumberFormatException();
                    }

                } catch (NumberFormatException ex) {

                    new Alert(
                        Alert.AlertType.ERROR,
                        "Capacity must be a positive whole number!"
                    ).showAndWait();

                    event.consume();
                }
            });

        // Generate ID and collect data
        dialog.setResultConverter(button -> {

            if (button == saveButton) {

                return new String[] {
                    String.format("LAB%03d", nextId++),
                    nameField.getText().trim(),
                    locationField.getText().trim(),
                    capacityField.getText().trim(),
                    statusBox.getValue()
                };
            }

            return null;
        });

        // Insert into original data list
        dialog.showAndWait().ifPresent(data -> {

            laboratoryData.add(data);

            new Alert(
                Alert.AlertType.INFORMATION,
                "Laboratory added successfully!"
            ).showAndWait();
        });
    }

    // Edit Laboratory
    private void editLaboratory() {

        String[] selected =
            table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(
                Alert.AlertType.WARNING,
                "Please select a laboratory to edit!"
            ).showAndWait();
            return;
        }

        Dialog<String[]> dialog = new Dialog<>();

        dialog.setTitle("Edit Laboratory");
        dialog.setHeaderText("Update Laboratory Information");

        ButtonType updateButton = new ButtonType(
            "Update", ButtonBar.ButtonData.OK_DONE
        );

        dialog.getDialogPane().getButtonTypes().addAll(
            updateButton, ButtonType.CANCEL
        );

        TextField nameField = new TextField(selected[1]);
        TextField locationField = new TextField(selected[2]);
        TextField capacityField = new TextField(selected[3]);

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Available", "Maintenance");
        statusBox.setValue(selected[4]);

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

        // Validate inputs
        dialog.getDialogPane().lookupButton(updateButton)
            .addEventFilter(ActionEvent.ACTION, event -> {

                if (nameField.getText().trim().isEmpty()
                        || locationField.getText().trim().isEmpty()
                        || capacityField.getText().trim().isEmpty()) {

                    new Alert(
                        Alert.AlertType.WARNING,
                        "Please fill in all fields!"
                    ).showAndWait();

                    event.consume();
                    return;
                }

                try {
                    int capacity = Integer.parseInt(
                        capacityField.getText().trim()
                    );

                    if (capacity <= 0) {
                        throw new NumberFormatException();
                    }

                } catch (NumberFormatException ex) {

                    new Alert(
                        Alert.AlertType.ERROR,
                        "Capacity must be a positive whole number!"
                    ).showAndWait();

                    event.consume();
                }
            });

        dialog.setResultConverter(button -> {

            if (button == updateButton) {

                return new String[] {
                    selected[0],
                    nameField.getText().trim(),
                    locationField.getText().trim(),
                    capacityField.getText().trim(),
                    statusBox.getValue()
                };
            }

            return null;
        });

        dialog.showAndWait().ifPresent(updatedData -> {

            int index = laboratoryData.indexOf(selected);

            if (index != -1) {
                laboratoryData.set(index, updatedData);
            }

            new Alert(
                Alert.AlertType.INFORMATION,
                "Laboratory updated successfully!"
            ).showAndWait();
        });
    }

    // Delete Laboratory
    private void deleteLaboratory() {

        String[] selected =
            table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(
                Alert.AlertType.WARNING,
                "Please select a laboratory to delete!"
            ).showAndWait();

            return;
        }

        Alert confirmation = new Alert(
            Alert.AlertType.CONFIRMATION
        );

        confirmation.setTitle("Delete Laboratory");
        confirmation.setHeaderText("Confirm Deletion");

        confirmation.setContentText(
            "Are you sure you want to delete "
            + selected[1] + "?"
        );

        confirmation.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                laboratoryData.remove(selected);

                new Alert(
                    Alert.AlertType.INFORMATION,
                    "Laboratory deleted successfully!"
                ).showAndWait();
            }
        });
    }
}
