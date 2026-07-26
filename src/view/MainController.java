package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import logic.SparePart;
import logic.InventoryParser;
import logic.InventoryService;
import logic.FileStorage;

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
    @FXML
    private Label deleteMessageLabel;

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

    public void updateTotalLabel() {
        double totalValue = 0;
        for (int i = 0; i < tableData.size(); i++) {
            SparePart p = (SparePart) tableData.get(i);
            totalValue = totalValue + (p.getPrice() * p.getQuantity());
        }
        totalLabel.setText("Total parts: " + tableData.size() + "   |   Total inventory value: Rs." + totalValue);
    }

    @FXML
    public void handleAddPart() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AddPartView.fxml"));
            Parent root = loader.load();
            AddController controller = loader.getController();
            controller.setup(parser, storage, tableData, this);

            Stage stage = new Stage();
            stage.setTitle("Add New Part");
            stage.setScene(new Scene(root, 320, 600));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening add part screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleDeletePart() {
        SparePart selected = (SparePart) table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            deleteMessageLabel.setText("No part selected to delete");
        } else {
            tableData.remove(selected);
            updateTotalLabel();

            SparePart[] currentArray = new SparePart[tableData.size()];
            for (int i = 0; i < tableData.size(); i++) {
                currentArray[i] = (SparePart) tableData.get(i);
            }
            storage.saveInventory(currentArray, "inventory.txt");
            storage.auditLog("DELETE_PART", selected.getCode(), selected.getQuantity(), "audit_log.txt");

            deleteMessageLabel.setText("Deleted: " + selected.getCode());
        }
    }
    @FXML
    public void handleSearchScreen() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("SearchView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Search Parts");
            stage.setScene(new Scene(root, 600, 500));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening search screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleUpdatePart() {
        SparePart selected = (SparePart) table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            System.out.println("No part selected to update");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("UpdatePartView.fxml"));
            Parent root = loader.load();
            UpdateController controller = loader.getController();
            controller.setup(parser, storage, tableData, this, table, selected);

            Stage stage = new Stage();
            stage.setTitle("Update Part");
            stage.setScene(new Scene(root, 320, 600));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening update part screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleLowStock() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("LowStockView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Low Stock Items");
            stage.setScene(new Scene(root, 450, 350));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening low stock screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleShowDealers() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("DealerView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Selected Dealers");
            stage.setScene(new Scene(root, 450, 300));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening dealer screen: " + e.getMessage());
        }
    }
    @FXML
    public void handleCheckoutScreen() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("CheckoutView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Checkout");
            stage.setScene(new Scene(root, 700, 600));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening checkout screen: " + e.getMessage());
        }
    }
}