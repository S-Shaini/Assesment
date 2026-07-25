package view;

import javafx.fxml.FXML;
import javafx.collections.ObservableList;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import model.SparePart;
import dataparser.InventoryParser;
import support.FileStorage;

public class AddController {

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

    public void setup(InventoryParser parser, FileStorage storage, ObservableList tableData, MainController mainController) {
        this.parser = parser;
        this.storage = storage;
        this.tableData = tableData;
        this.mainController = mainController;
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

        SparePart newPart = parser.createSparePart(values);

        if (newPart == null) {
            errorLabel.setText("Invalid data, check again");
        } else {
            boolean isDuplicate = false;
            for (int i = 0; i < tableData.size(); i++) {
                SparePart exist = (SparePart) tableData.get(i);
                if (exist.getCode().equals(newPart.getCode())) {
                    isDuplicate = true;
                }
            }

            if (isDuplicate) {
                errorLabel.setText("Part code already exists: " + newPart.getCode());
            } else {
                tableData.add(newPart);
                mainController.updateTotalLabel();

                SparePart[] currentArray = new SparePart[tableData.size()];
                for (int i = 0; i < tableData.size(); i++) {
                    currentArray[i] = (SparePart) tableData.get(i);
                }
                storage.saveInventory(currentArray, "inventory.txt");
                storage.auditLog("ADD_PART", newPart.getCode(), newPart.getQuantity(), "audit_log.txt");

                errorLabel.setText("Part added successfully!");
            }
        }
    }
}
