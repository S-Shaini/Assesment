package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryParser;
import logic.FileStorage;

public class AddController {

    @FXML
    private TextField codeField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField brandField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField quantityField;
    @FXML
    private TextField categoryField;
    @FXML
    private TextField dateField;
    @FXML
    private TextField imageField;
    @FXML
    private TextField thresholdField;
    @FXML
    private Label errorLabel;

    private InventoryParser parser;
    private FileStorage storage;
    private ArrayList inventory;
    private MainController mainController;

    public void setup(InventoryParser parser, FileStorage storage, ArrayList inventory, MainController mainController) {
        this.parser = parser;
        this.storage = storage;
        this.inventory = inventory;
        this.mainController = mainController;
    }

    @FXML
    public void handleSave() {
        String[] values = new String[9];
        values[0] = codeField.getText();
        values[1] = nameField.getText();
        values[2] = brandField.getText();
        values[3] = priceField.getText();
        values[4] = quantityField.getText();
        values[5] = categoryField.getText();
        values[6] = dateField.getText();
        values[7] = imageField.getText();
        values[8] = thresholdField.getText();

        String validation = validateInput(values);
        if (!validation.equals("OK")) {
            errorLabel.setText(validation);
            return;
        }

        SparePart newPart = parser.createSparePart(values);

        if (newPart == null) {
            errorLabel.setText("Invalid data, check again");
        } else {
            boolean isDuplicate = false;
            for (int i = 0; i < inventory.size(); i++) {
                SparePart exist = (SparePart) inventory.get(i);
                if (exist.getCode().equalsIgnoreCase(newPart.getCode())) {
                    isDuplicate = true;
                }
            }

            if (isDuplicate) {
                errorLabel.setText("Part code already exists: " + newPart.getCode());
            } else {
                inventory.add(newPart);
                mainController.refreshDisplay();

                SparePart[] currentArray = new SparePart[inventory.size()];
                for (int i = 0; i < inventory.size(); i++) {
                    currentArray[i] = (SparePart) inventory.get(i);
                }
                storage.saveInventory(currentArray, "inventory.txt");
                storage.auditLog("ADD_PART", newPart.getCode(), newPart.getQuantity(), "audit_log.txt");

                errorLabel.setText("Part added successfully! Low-stock threshold: " + newPart.getLowStockThreshold());
            }
        }
    }

    private String validateInput(String[] values) {
        String code = values[0].trim();
        if (code.equals("")) {
            return "Part code is required";
        }

        String name = values[1].trim();
        if (name.equals("") || !parser.hasLetter(name)) {
            return "Item name is required containing letters";
        }
        String brand = values[2].trim();
        if (brand.equals("")) {
            return "Brand is required";
        }

        String price = values[3].trim();
        price = price.replace("Rs.", "").replace("Rs", "").trim();
        if (price.equals("") || parser.textToDouble(price) == -1) {
            return "Price must be a positive number";
        }

        String quantity = values[4].trim();
        if (quantity.equals("") || parser.textToInt(quantity) == -1) {
            return "Quantity must be a whole number";
        }

        String category = values[5].trim();
        if (category.equals("") || !parser.hasLetter(category)) {
            return "Category is required";
        }

        String date = values[6].trim();
        if (!parser.isDateLike(date)) {
            return "Date is required (e.g. 10/10/2023)";
        }

        String threshold = values[8].trim();
        if (!threshold.equals("") && parser.textToInt(threshold) == -1) {
            return "Threshold must be a whole number";
        }

        return "OK";
    }
}
