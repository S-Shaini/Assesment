package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;
import java.util.ArrayList;
import logic.SparePart;
import logic.InventoryParser;
import logic.InventoryService;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import logic.FileStorage;

public class MainController {

    @FXML private GridPane inventoryGrid;
    @FXML private TextField selectedCodeField;
    @FXML private Label totalLabel;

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

        String[][] table = new String[inventory.size() + 1][8];
        table[0][0] = "Code";
        table[0][1] = "Item";
        table[0][2] = "Category";
        table[0][3] = "Qty";
        table[0][4] = "Threshold";
        table[0][5] = "Price";
        table[0][6] = "Date";
        table[0][7] = "Image";

        double totalValue = 0;
        for (int i = 0; i < inventory.size(); i++) {
            SparePart p = (SparePart) inventory.get(i);
            table[i + 1][0] = p.getCode();
            table[i + 1][1] = p.getItem();
            table[i + 1][2] = p.getCategory();
            table[i + 1][3] = "" + p.getQuantity();
            table[i + 1][4] = "" + p.getLowStockThreshold();
            table[i + 1][5] = "Rs." + p.getPrice();
            table[i + 1][6] = p.getDate();
            table[i + 1][7] = p.getImage();
            totalValue = totalValue + (p.getPrice() * p.getQuantity());
        }

        inventoryGrid.getChildren().clear();
        for (int row = 0; row < table.length; row++) {
            for (int col = 0; col < table[row].length; col++) {
                boolean isImageColumn = (col == 7 && row > 0);

                if (isImageColumn) {
                    inventoryGrid.add(buildImageCell(table[row][col]), col, row);
                } else {
                    Label cell = new Label(table[row][col]);
                    if (row == 0) {
                        cell.setStyle("-fx-font-weight: bold;");
                    }
                    inventoryGrid.add(cell, col, row);
                }
            }
        }

        totalLabel.setText("Total parts: " + inventory.size() + "   |   Total inventory value: Rs." + totalValue);
    }
    private javafx.scene.Node buildImageCell(String imageName) {
        if (imageName == null || imageName.trim().equals("")) {
            return new Label("No image");
        }

        File imageFile = new File("images/" + imageName.trim());
        if (!imageFile.exists()) {
            return new Label("No image");
        }

        Image picture = new Image(imageFile.toURI().toString());
        if (picture.isError()) {
            return new Label("No image");
        }

        ImageView view = new ImageView(picture);
        view.setFitWidth(80);
        view.setFitHeight(80);
        view.setPreserveRatio(true);
        return view;
    }
    @FXML
    public void handleDeletePart() {
        String code = selectedCodeField.getText();
        if (code == null || code.trim().equals("")) {
            showAlert("Enter a part code in the 'Part code' field before clicking Delete Part.");
            return;
        }

        SparePart target = null;
        for (int i = 0; i < inventory.size(); i++) {
            SparePart p = (SparePart) inventory.get(i);
            if (p.getCode().equalsIgnoreCase(code.trim())) {
                target = p;
            }
        }
        if (target == null) {
            showAlert("No part found with code '" + code.trim() + "'.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete part " + target.getCode() + " (" + target.getItem() + ")?",
                ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Confirm Delete");
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.YES) {
            SparePart toRemove = target;
            inventory.remove(toRemove);

            SparePart[] currentArray = new SparePart[inventory.size()];
            for (int i = 0; i < inventory.size(); i++) {
                currentArray[i] = (SparePart) inventory.get(i);
            }
            storage.saveInventory(currentArray, "inventory.txt");
            storage.auditLog("DELETE_PART", toRemove.getCode(), toRemove.getQuantity(), "audit_log.txt");

            refreshDisplay();
            selectedCodeField.clear();
            showAlert("Part " + toRemove.getCode() + " deleted.");
        }
    }
    @FXML
    public void handleAddPart() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AddView.fxml"));
            Parent root = loader.load();
            AddController controller = loader.getController();
            controller.setup(parser, storage, inventory, this);

            Stage stage = new Stage();
            stage.setTitle("Add Part");
            stage.setScene(new Scene(root, 380, 700));
            stage.show();
        } catch (Exception e) {
            System.out.println("Add part screen launch error: " + e.getMessage());
        }
    }

    @FXML
    public void handleUpdatePart() {
        String code = selectedCodeField.getText();
        if (code == null || code.trim().equals("")) {
            showAlert("Enter a part code in the 'Part code' field before clicking Update Part.");
            return;
        }

        SparePart selected = null;
        for (int i = 0; i < inventory.size(); i++) {
            SparePart p = (SparePart) inventory.get(i);
            if (p.getCode().equalsIgnoreCase(code.trim())) {
                selected = p;
            }
        }
        if (selected == null) {
            showAlert("No part found with code '" + code.trim() + "'.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("UpdateView.fxml"));
            Parent root = loader.load();
            UpdateController controller = loader.getController();
            controller.setup(parser, storage, inventory, this, selected);

            Stage stage = new Stage();
            stage.setTitle("Update Part");
            stage.setScene(new Scene(root, 380, 700));
            stage.show();
        } catch (Exception e) {
            System.out.println("Update part screen launch error: " + e.getMessage());
        }
    }


    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle("Malabe Spares Depot");
        alert.showAndWait();
    }
    @FXML
    public void handleReports() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("StockActivity.fxml"));
            Parent root = loader.load();
            StockActivityController controller = loader.getController();
            controller.setup(inventory, "audit_log.txt");

            Stage stage = new Stage();
            stage.setTitle("StockActivity");
            stage.setScene(new Scene(root, 720, 620));
            stage.show();
        } catch (Exception e) {
            System.out.println("StockActivity screen launch error: " + e.getMessage());
        }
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
            System.out.println("Search screen launch error: " + e.getMessage());
        }
    }
    @FXML
    public void handleShowDealers() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("DealerView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Selected Dealers");
            stage.setScene(new Scene(root, 650, 420));
            stage.show();
        } catch (Exception e) {
            System.out.println("Dealer screen launch error: " + e.getMessage());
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
            System.out.println("Checkout screen launch error: " + e.getMessage());
        }
    }
}