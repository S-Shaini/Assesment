package view;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.SparePart;
import dataparser.InventoryParser;
import service.InventoryService;

public class SearchController {

    @FXML private TextField categoryField;
    @FXML private TextField minPriceField;
    @FXML private TextField maxPriceField;
    @FXML private TextField keywordField;
    @FXML private Label resultLabel;

    @FXML private TableView resultsTable;
    @FXML private TableColumn codeCol;
    @FXML private TableColumn nameCol;
    @FXML private TableColumn categoryCol;
    @FXML private TableColumn quantityCol;
    @FXML private TableColumn priceCol;

    private InventoryParser parser = new InventoryParser();
    private InventoryService service = new InventoryService();

    @FXML
    public void initialize() {
        codeCol.setCellValueFactory(new PropertyValueFactory("code"));
        nameCol.setCellValueFactory(new PropertyValueFactory("item"));
        categoryCol.setCellValueFactory(new PropertyValueFactory("category"));
        quantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
        priceCol.setCellValueFactory(new PropertyValueFactory("price"));
    }

    @FXML
    public void handleSearch() {
        SparePart[] allItems = parser.loadInventory("inventory.txt");

        String category = categoryField.getText();
        String keyword = keywordField.getText();

        String minText = minPriceField.getText();
        String maxText = maxPriceField.getText();

        double minPrice = 0;
        if (!minText.equals("")) {
            minPrice = parser.textToDouble(minText);
        }

        double maxPrice = 999999999;
        if (!maxText.equals("")) {
            maxPrice = parser.textToDouble(maxText);
        }

        SparePart[] results = service.searchItems(allItems, category, minPrice, maxPrice, keyword);

        ObservableList resultsData = FXCollections.observableArrayList();
        for (int i = 0; i < results.length; i++) {
            resultsData.add(results[i]);
        }
        resultsTable.setItems(resultsData);

        resultLabel.setText("Found " + results.length + " matching parts");
    }
}
