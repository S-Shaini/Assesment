package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryParser;
import logic.InventoryService;
import logic.FileStorage;

public class MainController {

    @FXML private TextArea inventoryArea;
    @FXML private TextField selectedCodeField;
    @FXML private Label totalLabel;
    @FXML private Label deleteMessageLabel;

    private InventoryParser parser = new InventoryParser();
    private InventoryService service = new InventoryService();
    private FileStorage storage = new FileStorage();

    private ArrayList inventory = new ArrayList();

    @FXML
    public void initialize() {
        SparePart[] allItems = parser.loadInventory("inventory.txt");

        inventory.clear();
        for (int i = 0; i < allItems.length; i++) {
            inventory.add(allItems[i]);
        }

        refreshDisplay();
    }



    private SparePart findByCode(String code) {
        for (int i = 0; i < inventory.size(); i++) {
            SparePart p = (SparePart) inventory.get(i);
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        return null;
    }
    public void refreshDisplay() {
        SparePart[] currentArray = new SparePart[inventory.size()];
        for (int i = 0; i < inventory.size(); i++) {
            currentArray[i] = (SparePart) inventory.get(i);
        }
        SparePart[] sorted = service.sortItems(currentArray);
        inventory.clear();
        for (int i = 0; i < sorted.length; i++) {
            inventory.add(sorted[i]);
        }

        String text = "Code | Item | Category | Qty | Price\n";

        double totalValue = 0;
        for (int i = 0; i < inventory.size(); i++) {
            SparePart p = (SparePart) inventory.get(i);
            text = text + p.getCode() + " | " + p.getItem() + " | " + p.getCategory()
                    + " | " + p.getQuantity() + " | Rs." + p.getPrice() + "\n";
            totalValue = totalValue + (p.getPrice() * p.getQuantity());
        }
        inventoryArea.setText(text);

        totalLabel.setText("Total parts: " + inventory.size() + "   |   Total inventory value: Rs." + totalValue);
    }
    @FXML
    public void handleAddPart() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AddView.fxml"));
            Parent root = loader.load();
            AddController controller = loader.getController();
            controller.setup(parser, storage, inventory, this);

            Stage stage = new Stage();
            stage.setTitle("Add New Part");
            stage.setScene(new Scene(root, 320, 600));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening add part screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleDeletePart() {
        String code = selectedCodeField.getText().trim();

        if (code.equals("")) {
            deleteMessageLabel.setText("Type a part code first");
            return;
        }

        SparePart selected = findByCode(code);
        if (selected == null) {
            deleteMessageLabel.setText("No part found with code: " + code);
            return;
        }

        inventory.remove(selected);
        refreshDisplay();

        SparePart[] currentArray = new SparePart[inventory.size()];
        for (int i = 0; i < inventory.size(); i++) {
            currentArray[i] = (SparePart) inventory.get(i);
        }
        storage.saveInventory(currentArray, "inventory.txt");
        storage.auditLog("DELETE_PART", selected.getCode(), selected.getQuantity(), "audit_log.txt");

        deleteMessageLabel.setText("Deleted: " + selected.getCode());
        selectedCodeField.clear();
    }

    @FXML
    public void handleSearchScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchView.fxml"));
            Parent root = loader.load();
            SearchController controller = loader.getController();
            controller.setup(inventory);

            Stage stage = new Stage();
            stage.setTitle("Search Parts");
            stage.setScene(new Scene(root, 600, 500));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening search screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleUpdatePart() {
        String code = selectedCodeField.getText().trim();

        if (code.equals("")) {
            deleteMessageLabel.setText("Type a part code first");
            return;
        }

        SparePart selected = findByCode(code);
        if (selected == null) {
            deleteMessageLabel.setText("No part found with code: " + code);
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("UpdateView.fxml"));
            Parent root = loader.load();
            UpdateController controller = loader.getController();
            controller.setup(parser, storage, inventory, this, selected);

            Stage stage = new Stage();
            stage.setTitle("Update Part");
            stage.setScene(new Scene(root, 320, 600));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening update part screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleLowStock() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LowStock.fxml"));
            Parent root = loader.load();
            LowStockController controller = loader.getController();
            controller.setup(inventory);

            Stage stage = new Stage();
            stage.setTitle("Low Stock Items");
            stage.setScene(new Scene(root, 450, 350));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening low stock screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleShowDealers() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("DealerView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Selected Dealers");
            stage.setScene(new Scene(root, 450, 300));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening dealer screen: " + e.getMessage());
        }
    }

    @FXML
    public void handleCheckoutScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("CheckoutView.fxml"));
            Parent root = loader.load();
            CheckoutController controller = loader.getController();
            controller.setup(inventory, storage, this);

            Stage stage = new Stage();
            stage.setTitle("Checkout");
            stage.setScene(new Scene(root, 700, 600));
            stage.show();
        } catch (Exception e) {
            System.out.println("Error opening checkout screen: " + e.getMessage());
        }
    }
}