package view;

import javafx.fxml.FXML;
import javafx.collections.ObservableList;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import model.SparePart;
import dataparser.InventoryParser;
import support.FileStorage;

public class UpdateController {

    @FXML private TextField codeField;
    @FXML private TextField nameField;
    @FXML private TextField brandField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private TextField categoryField;
    @FXML private TextField dateField;
    @FXML private TextField imageField;
    @FXML private Label errorLabel;

    private InventoryParser parser;
    private FileStorage storage;
    private ObservableList tableData;
    private MainController mainController;
    private TableView table;
    private SparePart selected;

    public void setup(InventoryParser parserIn, FileStorage storageIn, ObservableList tableDataIn, MainController mainControllerIn, TableView tableIn, SparePart selectedIn) {
        parser = parserIn;
        storage = storageIn;
        tableData = tableDataIn;
        mainController = mainControllerIn;
        table = tableIn;
        selected = selectedIn;

        codeField.setText(selected.getCode());
        nameField.setText(selected.getItem());
        brandField.setText(selected.getBrand());
        priceField.setText(String.valueOf(selected.getPrice()));
        quantityField.setText(String.valueOf(selected.getQuantity()));
        categoryField.setText(selected.getCategory());
        dateField.setText(selected.getDate());
        imageField.setText(selected.getImage());
    }

    @FXML
    public void handleSave() {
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
            mainController.updateTotalLabel();

            SparePart[] currentArray = new SparePart[tableData.size()];
            for (int i = 0; i < tableData.size(); i++) {
                currentArray[i] = (SparePart) tableData.get(i);
            }
            storage.saveInventory(currentArray, "inventory.txt");
            storage.auditLog("UPDATE_PART", updatedPart.getCode(), updatedPart.getQuantity(), "audit_log.txt");

            errorLabel.setText("Part updated successfully!");
        }
    }
}
