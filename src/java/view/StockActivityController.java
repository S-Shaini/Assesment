package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import logic.SparePart;
import logic.InventoryService;

public class StockActivityController {

    @FXML private TextArea lowStockArea;
    @FXML private Label lowStockCountLabel;
    @FXML private TextArea logArea;
    @FXML private Label logCountLabel;

    private ArrayList sharedInventory;
    private String logFilePath;
    private InventoryService service = new InventoryService();

    public void setup(ArrayList sharedItems, String logFilePathIn) {
        sharedInventory = sharedItems;
        logFilePath = logFilePathIn;
        refreshAll();
    }

    @FXML
    public void handleRefresh() {
        refreshAll();
    }

    private void refreshAll() {
        refreshLowStock();
        loadLog();
    }

    private void refreshLowStock() {
        SparePart[] allItems = new SparePart[sharedInventory.size()];
        for (int i = 0; i < sharedInventory.size(); i++) {
            allItems[i] = (SparePart) sharedInventory.get(i);
        }

        SparePart[] lowStockItems = service.getLowStockItems(allItems);

        String text = "Code | Item | Quantity | Threshold\n";
        for (int i = 0; i < lowStockItems.length; i++) {
            SparePart p = lowStockItems[i];
            text = text + p.getCode() + " | " + p.getItem() + " | "
                    + p.getQuantity() + " | " + p.getLowStockThreshold() + "\n";
        }
        lowStockArea.setText(text);
        lowStockCountLabel.setText("Low stock items: " + lowStockItems.length);
    }

    private void loadLog() {
        File file = new File(logFilePath);
        if (!file.exists()) {
            logArea.setText("No audit log entries yet.");
            logCountLabel.setText("0 entries");
            return;
        }

        String text = "";
        int lineCount = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                if (!line.trim().equals("")) {
                    text = text + line + "\n";
                    lineCount++;
                }
                line = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            text = text + "Error reading audit log: " + e.getMessage();
        }

        logArea.setText(text);
        logCountLabel.setText(lineCount + " entries");
    }
}