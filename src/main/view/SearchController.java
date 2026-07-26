package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryParser;
import logic.InventoryService;

public class SearchController {

    @FXML private TextField categoryField;
    @FXML private TextField minPriceField;
    @FXML private TextField maxPriceField;
    @FXML private TextField keywordField;
    @FXML private Label resultLabel;
    @FXML private TextArea resultsArea;

    private InventoryParser parser = new InventoryParser();
    private InventoryService service = new InventoryService();
    private ArrayList sharedItems;

    public void setup(ArrayList sharedItems) {
        this.sharedItems = sharedItems;
    }

    @FXML
    public void handleSearch() {
        SparePart[] allItems = new SparePart[sharedItems.size()];
        for (int i = 0; i < sharedItems.size(); i++) {
            allItems[i] = (SparePart) sharedItems.get(i);
        }

        String category = categoryField.getText();
        String keyword = keywordField.getText();

        String minText = minPriceField.getText().trim();
        String maxText = maxPriceField.getText().trim();

        double minPrice = 0;
        if (!minText.equals("")) {
            minPrice = parser.textToDouble(minText);
            if (minPrice == -1) {
                resultLabel.setText("Min price must be a valid number");
                return;
            }
        }

        double maxPrice = 9999999;
        if (!maxText.equals("")) {
            maxPrice = parser.textToDouble(maxText);
            if (maxPrice == -1) {
                resultLabel.setText("Max price must be a valid number");
                return;
            }
        }

        if (minPrice > maxPrice) {
            resultLabel.setText("Min price cannot be greater than max price");
            return;
        }

        SparePart[] results = service.searchItems(allItems, category, minPrice, maxPrice, keyword);

        String text = "Code | Item | Category | Qty | Price\n";
        for (int i = 0; i < results.length; i++) {
            SparePart p = results[i];
            text = text + p.getCode() + " | " + p.getItem() + " | " + p.getCategory()
                    + " | " + p.getQuantity() + " | Rs." + p.getPrice() + "\n";
        }
        resultsArea.setText(text);

        resultLabel.setText("Found " + results.length + " matching parts");
    }
}