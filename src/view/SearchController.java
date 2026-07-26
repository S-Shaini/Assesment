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

        String text = pad("Code", 8) + pad("Item", 26) + pad("Category", 12) + pad("Qty", 6) + "Price" + "\n";
        for (int i = 0; i < results.length; i++) {
            SparePart p = results[i];
            text = text + pad(p.getCode(), 8);
            text = text + pad(p.getItem(), 26);
            text = text + pad(p.getCategory(), 12);
            text = text + pad("" + p.getQuantity(), 6);
            text = text + "Rs." + p.getPrice();
            text = text + "\n";
        }
        resultsArea.setText(text);

        resultLabel.setText("Found " + results.length + " matching parts");
    }

    private String pad(String value, int width) {
        String result = value;
        while (result.length() < width) {
            result = result + " ";
        }
        return result;
    }
}