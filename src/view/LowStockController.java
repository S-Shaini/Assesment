package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryService;

public class LowStockController {

    @FXML private TextArea lowStockArea;
    @FXML private Label countLabel;

    public void setup(ArrayList sharedItems) {
        SparePart[] allItems = new SparePart[sharedItems.size()];
        for (int i = 0; i < sharedItems.size(); i++) {
            allItems[i] = (SparePart) sharedItems.get(i);
        }

        InventoryService service = new InventoryService();
        SparePart[] lowStockItems = service.getLowStockItems(allItems);

        String text = "Code | Item | Quantity | Threshold\n";
        for (int i = 0; i < lowStockItems.length; i++) {
            SparePart p = lowStockItems[i];
            text = text + p.getCode() + " | " + p.getItem() + " | "
                    + p.getQuantity() + " | " + p.getLowStockThreshold() + "\n";
        }
        lowStockArea.setText(text);

        countLabel.setText("Low stock items: " + lowStockItems.length);
    }
}