package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryParser;
import logic.FileStorage;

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
    private ArrayList inventory;
    private MainController mainController;
    private SparePart selected;

    public void setup(InventoryParser parserIn, FileStorage storageIn, ArrayList inventoryIn, MainController mainControllerIn, SparePart selectedIn) {
        parser = parserIn;
        storage = storageIn;
        inventory = inventoryIn;
        mainController = mainControllerIn;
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
            errorLabel.setText("Invalid data ,check again");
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

            mainController.refreshDisplay();

            SparePart[] currentArray = new SparePart[inventory.size()];
            for (int i = 0; i < inventory.size(); i++) {
                currentArray[i] = (SparePart) inventory.get(i);
            }
            storage.saveInventory(currentArray, "inventory.txt");
            storage.auditLog("UPDATE_PART", updatedPart.getCode(), updatedPart.getQuantity(), "audit_log.txt");

            errorLabel.setText("Part updated successfully!");
        }
    }
}