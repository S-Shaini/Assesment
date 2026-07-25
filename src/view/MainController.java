package view;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import model.SparePart;
import dataparser.InventoryParser;
import service.InventoryService;
import support.FileStorage;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private TableView table;

    @FXML
    private TableColumn codeCol;

    @FXML
    private TableColumn nameCol;

    @FXML
    private TableColumn categoryCol;

    @FXML
    private TableColumn quantityCol;

    @FXML
    private TableColumn priceCol;

    @FXML
    private Label totalLabel;

    private InventoryParser parser = new InventoryParser();
    private InventoryService service = new InventoryService();
    private FileStorage storage = new FileStorage();
    private ObservableList tableData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        codeCol.setCellValueFactory(new PropertyValueFactory("code"));
        nameCol.setCellValueFactory(new PropertyValueFactory("item"));
        categoryCol.setCellValueFactory(new PropertyValueFactory("category"));
        quantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
        priceCol.setCellValueFactory(new PropertyValueFactory("price"));

        SparePart[] allItems = parser.loadInventory("inventory.txt");
        SparePart[] sortedItems = service.sortItems(allItems);

        for (int i = 0; i < sortedItems.length; i++) {
            tableData.add(sortedItems[i]);
        }
        table.setItems(tableData);

        updateTotalLabel();
    }

    private void updateTotalLabel() {
        double totalValue = 0;
        for (int i = 0; i < tableData.size(); i++) {
            SparePart p = (SparePart) tableData.get(i);
            totalValue = totalValue + (p.getPrice() * p.getQuantity());
        }
        totalLabel.setText("Total parts: " + tableData.size() + "   |   Total inventory value: Rs." + totalValue);
    }

    @FXML
    public void handleAddPart() {
        TextField codeField = new TextField();
        TextField nameField = new TextField();
        TextField brandField = new TextField();
        TextField priceField = new TextField();
        TextField quantityField = new TextField();
        TextField categoryField = new TextField();
        TextField dateField = new TextField();
        TextField imageField = new TextField();

        VBox form = new VBox(8);
        form.getChildren().add(new Label("Code:"));
        form.getChildren().add(codeField);
        form.getChildren().add(new Label("Name:"));
        form.getChildren().add(nameField);
        form.getChildren().add(new Label("Brand:"));
        form.getChildren().add(brandField);
        form.getChildren().add(new Label("Price:"));
        form.getChildren().add(priceField);
        form.getChildren().add(new Label("Quantity:"));
        form.getChildren().add(quantityField);
        form.getChildren().add(new Label("Category:"));
        form.getChildren().add(categoryField);
        form.getChildren().add(new Label("Date:"));
        form.getChildren().add(dateField);
        form.getChildren().add(new Label("Image:"));
        form.getChildren().add(imageField);

        Button saveButton = new Button("Save");
        Label errorLabel = new Label("");
        form.getChildren().add(saveButton);
        form.getChildren().add(errorLabel);

        saveButton.setOnAction(saveEvent -> {
            String[] values = new String[8];
            values[0] = codeField.getText();
            values[1] = nameField.getText();
            values[2] = brandField.getText();
            values[3] = priceField.getText();
            values[4] = quantityField.getText();
            values[5] = categoryField.getText();
            values[6] = dateField.getText();
            values[7] = imageField.getText();

            SparePart newPart = parser.createSparePart(values);

            if (newPart == null) {
                errorLabel.setText("Invalid data - check code, price, and quantity");
            } else {
                boolean isDuplicate = false;
                for (int i = 0; i < tableData.size(); i++) {
                    SparePart existing = (SparePart) tableData.get(i);
                    if (existing.getCode().equals(newPart.getCode())) {
                        isDuplicate = true;
                    }
                }

                if (isDuplicate) {
                    errorLabel.setText("Part code already exists: " + newPart.getCode());
                } else {
                    tableData.add(newPart);
                    updateTotalLabel();

                    SparePart[] currentArray = new SparePart[tableData.size()];
                    for (int i = 0; i < tableData.size(); i++) {
                        currentArray[i] = (SparePart) tableData.get(i);
                    }
                    storage.saveInventory(currentArray, "inventory.txt");
                    storage.auditLog("ADD_PART", newPart.getCode(), newPart.getQuantity(), "audit_log.txt");

                    errorLabel.setText("Part added successfully!");
                }
            }
        });

        Stage formStage = new Stage();
        formStage.setTitle("Add New Part");
        formStage.setScene(new Scene(form, 320, 650));
        formStage.show();
    }

    @FXML
    public void handleDeletePart() {
        SparePart selected = (SparePart) table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            System.out.println("No part selected to delete");
        } else {
            tableData.remove(selected);
            updateTotalLabel();

            SparePart[] currentArray = new SparePart[tableData.size()];
            for (int i = 0; i < tableData.size(); i++) {
                currentArray[i] = (SparePart) tableData.get(i);
            }
            storage.saveInventory(currentArray, "inventory.txt");
            storage.auditLog("DELETE_PART", selected.getCode(), selected.getQuantity(), "audit_log.txt");
        }
    }
    @FXML
    public void handleUpdatePart() {
        SparePart selected = (SparePart) table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            System.out.println("No part selected to update");
            return;
        }

        TextField codeField = new TextField(selected.getCode());
        TextField nameField = new TextField(selected.getItem());
        TextField brandField = new TextField(selected.getBrand());
        TextField priceField = new TextField(String.valueOf(selected.getPrice()));
        TextField quantityField = new TextField(String.valueOf(selected.getQuantity()));
        TextField categoryField = new TextField(selected.getCategory());
        TextField dateField = new TextField(selected.getDate());
        TextField imageField = new TextField(selected.getImage());

        VBox form = new VBox(8);
        form.getChildren().add(new Label("Code:"));
        form.getChildren().add(codeField);
        form.getChildren().add(new Label("Name:"));
        form.getChildren().add(nameField);
        form.getChildren().add(new Label("Brand:"));
        form.getChildren().add(brandField);
        form.getChildren().add(new Label("Price:"));
        form.getChildren().add(priceField);
        form.getChildren().add(new Label("Quantity:"));
        form.getChildren().add(quantityField);
        form.getChildren().add(new Label("Category:"));
        form.getChildren().add(categoryField);
        form.getChildren().add(new Label("Date:"));
        form.getChildren().add(dateField);
        form.getChildren().add(new Label("Image:"));
        form.getChildren().add(imageField);

        Button saveButton = new Button("Save Changes");
        Label errorLabel = new Label("");
        form.getChildren().add(saveButton);
        form.getChildren().add(errorLabel);

        saveButton.setOnAction(saveEvent -> {
            String[] values = new String[8];
            values[0] = codeField.getText();
            values[1] = nameField.getText();
            values[2] = brandField.getText();
            values[3] = priceField.getText();
            values[4] = quantityField.getText();
            values[5] = categoryField.getText();
            values[6] = dateField.getText();
            values[7] = imageField.getText();

            SparePart updatedPart = parser.createSparePart(values);

            if (updatedPart == null) {
                errorLabel.setText("Invalid data - check code, price, and quantity");
            } else {
                selected.setCode(updatedPart.getCode());
                selected.setItem(updatedPart.getItem());
                selected.setBrand(updatedPart.getBrand());
                selected.setPrice(updatedPart.getPrice());
                selected.setQuantity(updatedPart.getQuantity());
                selected.setCategory(updatedPart.getCategory());
                selected.setDate(updatedPart.getDate());
                selected.setImage(updatedPart.getImage());
                selected.setLowStockThreshold(updatedPart.getLowStockThreshold());

                table.refresh();
                updateTotalLabel();

                SparePart[] currentArray = new SparePart[tableData.size()];
                for (int i = 0; i < tableData.size(); i++) {
                    currentArray[i] = (SparePart) tableData.get(i);
                }
                storage.saveInventory(currentArray, "inventory.txt");
                storage.auditLog("UPDATE_PART", updatedPart.getCode(), updatedPart.getQuantity(), "audit_log.txt");

                errorLabel.setText("Part updated successfully!");
            }
        });
        @FXML
        public void handleLowStock() {
            SparePart[] currentArray = new SparePart[tableData.size()];
            for (int i = 0; i < tableData.size(); i++) {
                currentArray[i] = (SparePart) tableData.get(i);
            }

            SparePart[] lowStockItems = service.getLowStockItems(currentArray);

            TableView lowStockTable = new TableView();

            TableColumn lowCodeCol = new TableColumn("Code");
            lowCodeCol.setCellValueFactory(new PropertyValueFactory("code"));
            TableColumn lowNameCol = new TableColumn("Item");
            lowNameCol.setCellValueFactory(new PropertyValueFactory("item"));
            TableColumn lowQuantityCol = new TableColumn("Quantity");
            lowQuantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
            TableColumn lowThresholdCol = new TableColumn("Threshold");
            lowThresholdCol.setCellValueFactory(new PropertyValueFactory("lowStockThreshold"));

            lowStockTable.getColumns().add(lowCodeCol);
            lowStockTable.getColumns().add(lowNameCol);
            lowStockTable.getColumns().add(lowQuantityCol);
            lowStockTable.getColumns().add(lowThresholdCol);

            ObservableList lowStockData = FXCollections.observableArrayList();
            for (int i = 0; i < lowStockItems.length; i++) {
                lowStockData.add(lowStockItems[i]);
            }
            lowStockTable.setItems(lowStockData);

            Label countLabel = new Label("Low stock items: " + lowStockItems.length);

            VBox layout2 = new VBox(8);
            layout2.getChildren().add(countLabel);
            layout2.getChildren().add(lowStockTable);

            Stage lowStockStage = new Stage();
            lowStockStage.setTitle("Low Stock Items");
            lowStockStage.setScene(new Scene(layout2, 450, 350));
            lowStockStage.show();
        }

        Stage formStage = new Stage();
        formStage.setTitle("Update Part");
        formStage.setScene(new Scene(form, 320, 650));
        formStage.show();
    }
}