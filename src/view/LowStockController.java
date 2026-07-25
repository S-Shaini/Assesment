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

public class LowStockController {

    @FXML private TableView lowStockTable;
    @FXML private TableColumn lowCodeCol;
    @FXML private TableColumn lowNameCol;
    @FXML private TableColumn lowQuantityCol;
    @FXML private TableColumn lowThresholdCol;
    @FXML private Label countLabel;

    @FXML
    public void initialize() {
        lowCodeCol.setCellValueFactory(new PropertyValueFactory("code"));
        lowNameCol.setCellValueFactory(new PropertyValueFactory("item"));
        lowQuantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
        lowThresholdCol.setCellValueFactory(new PropertyValueFactory("lowStockThreshold"));

        InventoryParser parser = new InventoryParser();
        SparePart[] allItems = parser.loadInventory("inventory.txt");

        InventoryService service = new InventoryService();
        SparePart[] lowStockItems = service.getLowStockItems(allItems);

        ObservableList lowStockData = FXCollections.observableArrayList();
        for (int i = 0; i < lowStockItems.length; i++) {
            lowStockData.add(lowStockItems[i]);
        }
        lowStockTable.setItems(lowStockData);

        countLabel.setText("Low stock items: " + lowStockItems.length);
    }
}
