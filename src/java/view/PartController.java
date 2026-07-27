package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryParser;
import logic.FileStorage;

public class PartController {

    @FXML private TextField codeField;
    @FXML private TextField nameField;
    @FXML private TextField brandField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private TextField categoryField;
    @FXML private TextField dateField;
    @FXML private TextField imageField;
    @FXML private TextField thresholdField;
    @FXML private Label errorLabel;
    @FXML private Label formTitleLabel;

    private InventoryParser parser;
    private FileStorage storage;
    private ArrayList inventory;
    private MainController mainController;
    private SparePart selected;
    private String mode = "ADD";

    public void setup(InventoryParser parserIn, FileStorage storageIn, ArrayList inventoryIn, MainController mainControllerIn, String startCode, String modeIn) {
        parser = parserIn;
        storage = storageIn;
        inventory = inventoryIn;
        mainController = mainControllerIn;
        mode = modeIn;

        if (mode.equals("UPDATE")) {
            selected = findByCode(startCode);
            if (selected != null) {
                codeField.setText(selected.getCode());
                nameField.setText(selected.getItem());
                brandField.setText(selected.getBrand());
                priceField.setText(String.valueOf(selected.getPrice()));
                quantityField.setText(String.valueOf(selected.getQuantity()));
                categoryField.setText(selected.getCategory());
                dateField.setText(selected.getDate());
                imageField.setText(selected.getImage());
                thresholdField.setText(String.valueOf(selected.getLowStockThreshold()));
                formTitleLabel.setText("Update Part: " + selected.getCode());
                errorLabel.setText("Editing existing part. Change fields and click Save.");
            } else {
                formTitleLabel.setText("Update Part");
                errorLabel.setText("No part found with code '" + startCode + "'. Close this window, enter a valid code in the main screen, and click Update Part again.");
            }
        } else {
            selected = null;
            formTitleLabel.setText("Add Part");
            if (startCode != null && !startCode.trim().equals("")) {
                codeField.setText(startCode.trim());
            }
            errorLabel.setText("Enter details for the new part and click Save.");
        }
    }

    private SparePart findByCode(String code) {
        if (code == null || code.trim().equals("")) {
            return null;
        }
        String trimmed = code.trim();
        for (int i = 0; i < inventory.size(); i++) {
            SparePart p = (SparePart) inventory.get(i);
            if (p.getCode().equalsIgnoreCase(trimmed)) {
                return p;
            }
        }
        return null;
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

        String newCode = values[0].trim();

        if (mode.equals("UPDATE")) {
            if (selected == null) {
                errorLabel.setText("No existing part loaded. Update requires a valid existing part code.");
                return;
            }

            for (int i = 0; i < inventory.size(); i++) {
                SparePart other = (SparePart) inventory.get(i);
                if (other != selected && other.getCode().equalsIgnoreCase(newCode)) {
                    errorLabel.setText("Part code already exists: " + newCode);
                    return;
                }
            }

            SparePart updatedPart = parser.createSparePart(values);
            if (updatedPart == null) {
                errorLabel.setText("Invalid data, check again");
                return;
            }

            selected.setCode(updatedPart.getCode());
            selected.setItem(updatedPart.getItem());
            selected.setBrand(updatedPart.getBrand());
            selected.setPrice(updatedPart.getPrice());
            selected.setQuantity(updatedPart.getQuantity());
            selected.setCategory(updatedPart.getCategory());
            selected.setDate(updatedPart.getDate());
            selected.setImage(updatedPart.getImage());
            selected.setLowStockThreshold(updatedPart.getLowStockThreshold());

            saveAndLog("UPDATE_PART", updatedPart.getCode(), updatedPart.getQuantity());
            formTitleLabel.setText("Update Part: " + selected.getCode());
            errorLabel.setText("Part updated successfully! Low-stock threshold: " + updatedPart.getLowStockThreshold());

        } else {
            boolean isDuplicate = false;
            for (int i = 0; i < inventory.size(); i++) {
                SparePart exist = (SparePart) inventory.get(i);
                if (exist.getCode().equalsIgnoreCase(newCode)) {
                    isDuplicate = true;
                }
            }
            if (isDuplicate) {
                errorLabel.setText("Part code already exists: " + newCode + ". Use Update Part instead.");
                return;
            }

            SparePart newPart = parser.createSparePart(values);
            if (newPart == null) {
                errorLabel.setText("Invalid data, check again");
                return;
            }

            inventory.add(newPart);
            saveAndLog("ADD_PART", newPart.getCode(), newPart.getQuantity());
            errorLabel.setText("Part added successfully! Low-stock threshold: " + newPart.getLowStockThreshold());
            selected = newPart;
            mode = "UPDATE";
            formTitleLabel.setText("Update Part: " + selected.getCode());
        }
    }

    @FXML
    public void handleDelete() {
        if (selected == null) {
            errorLabel.setText("No existing part loaded to delete.");
            return;
        }

        inventory.remove(selected);
        saveAndLog("DELETE_PART", selected.getCode(), selected.getQuantity());
        errorLabel.setText("Part deleted: " + selected.getCode());
        selected = null;

        codeField.clear();
        nameField.clear();
        brandField.clear();
        priceField.clear();
        quantityField.clear();
        categoryField.clear();
        dateField.clear();
        imageField.clear();
        thresholdField.clear();
    }

    private void saveAndLog(String action, String code, int quantity) {
        mainController.refreshDisplay();

        SparePart[] currentArray = new SparePart[inventory.size()];
        for (int i = 0; i < inventory.size(); i++) {
            currentArray[i] = (SparePart) inventory.get(i);
        }
        storage.saveInventory(currentArray, "inventory.txt");
        storage.auditLog(action, code, quantity, "audit_log.txt");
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
            return "Date is required and must contain numbers (e.g. 10/10/2023)";
        }
        String threshold = values[8].trim();
        if (!threshold.equals("") && parser.textToInt(threshold) == -1) {
            return "Threshold must be a whole number";
        }
        return "OK";
    }
}