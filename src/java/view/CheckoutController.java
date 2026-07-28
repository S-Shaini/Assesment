package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import java.util.ArrayList;
import logic.SparePart;
import logic.PurchaseItem;
import logic.Sale;
import logic.InventoryParser;
import logic.SaleService;
import logic.FileStorage;
import javafx.scene.layout.GridPane;

public class CheckoutController {


    @FXML private TextField codeField;
    @FXML private TextField quantityField;
    @FXML private Label cartMessageLabel;
    @FXML private GridPane availableGrid;
    @FXML private GridPane cartGrid;

    @FXML private Label totalLabel;
    @FXML private Label checkoutMessageLabel;

    private InventoryParser parser = new InventoryParser();
    private SaleService saleService = new SaleService();
    private FileStorage storage;

    private ArrayList sharedItems;
    private MainController mainController;
    private ArrayList cart = new ArrayList();
    private int saleCounter = 1;

    public void setup(ArrayList sharedItems, FileStorage storage, MainController mainController) {
        this.sharedItems = sharedItems;
        this.storage = storage;
        this.mainController = mainController;
        refreshAvailableDisplay();
        refreshCartDisplay();
    }

    private SparePart findByCode(String code) {
        for (int i = 0; i < sharedItems.size(); i++) {
            SparePart p = (SparePart) sharedItems.get(i);
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        return null;
    }

    private void refreshCartDisplay() {
        boolean hasEngine = false;
        boolean hasElectrical = false;

        String[][] table = new String[cart.size() + 1][6];
        table[0] = new String[]{"Code", "Item", "Qty", "Unit Price", "Subtotal", "Discount"};

        for (int i = 0; i < cart.size(); i++) {
            PurchaseItem line = (PurchaseItem) cart.get(i);
            SparePart part = line.getItem();
            int quantity = line.getQuantity();
            double subtotal = part.getPrice() * quantity;
            String discountNote = "-";

            if (quantity >= 3) {
                double bulkDiscount = subtotal * 0.05;
                subtotal = subtotal - bulkDiscount;
                discountNote = "5% bulk";
            }

            if (part.getCategory().equals("ENGINE")) hasEngine = true;
            if (part.getCategory().equals("ELECTRICAL")) hasElectrical = true;

            table[i + 1][0] = part.getCode();
            table[i + 1][1] = part.getItem();
            table[i + 1][2] = String.valueOf(quantity);
            table[i + 1][3] = "Rs." + part.getPrice();
            table[i + 1][4] = "Rs." + subtotal;
            table[i + 1][5] = discountNote;
        }

        cartGrid.getChildren().clear();
        for (int row = 0; row < table.length; row++) {
            for (int col = 0; col < table[row].length; col++) {
                Label cell = new Label(table[row][col]);
                if (row == 0) {
                    cell.setStyle("-fx-font-weight: bold;");
                }
                cartGrid.add(cell, col, row);
            }
        }

        if (hasEngine && hasElectrical) {
            Label comboNote = new Label("Engine + Electrical combo discount: extra 10% off total at checkout");
            comboNote.setStyle("-fx-font-style: italic;");
            cartGrid.add(comboNote, 0, table.length, 6, 1);
        }
    }
    private void refreshAvailableDisplay() {
        String[][] table = new String[sharedItems.size() + 1][5];
        table[0] = new String[]{"Code", "Item", "Category", "In Stock", "Price"};

        for (int i = 0; i < sharedItems.size(); i++) {
            SparePart p = (SparePart) sharedItems.get(i);
            table[i + 1][0] = p.getCode();
            table[i + 1][1] = p.getItem();
            table[i + 1][2] = p.getCategory();
            table[i + 1][3] = String.valueOf(p.getQuantity());
            table[i + 1][4] = "Rs." + p.getPrice();
        }

        availableGrid.getChildren().clear();
        for (int row = 0; row < table.length; row++) {
            for (int col = 0; col < table[row].length; col++) {
                Label cell = new Label(table[row][col]);
                if (row == 0) {
                    cell.setStyle("-fx-font-weight: bold;");
                }
                availableGrid.add(cell, col, row);
            }
        }
    }

    @FXML
    public void handleAddToCart() {
        String code = codeField.getText().trim();
        if (code.equals("")) {
            cartMessageLabel.setText("Type a part code first");
            return;
        }

        SparePart selected = findByCode(code);
        if (selected == null) {
            cartMessageLabel.setText("No part found with code: " + code);
            return;
        }

        String quantityText = quantityField.getText();
        int quantity = parser.textToInt(quantityText);

        if (quantity == -1 || quantity <= 0) {
            cartMessageLabel.setText("Enter a valid quantity");
            return;
        }

        int alreadyInCart = 0;
        PurchaseItem existingLine = null;
        for (int i = 0; i < cart.size(); i++) {
            PurchaseItem line = (PurchaseItem) cart.get(i);
            if (line.getItem().getCode().equals(selected.getCode())) {
                alreadyInCart = line.getQuantity();
                existingLine = line;
            }
        }

        int totalRequested = alreadyInCart + quantity;
        if (totalRequested > selected.getQuantity()) {
            cartMessageLabel.setText("Not enough stock - only " + selected.getQuantity()
                    + " available (" + alreadyInCart + " already in cart)");
            return;
        }

        if (existingLine != null) {
            existingLine.setQuantity(totalRequested);
        } else {
            PurchaseItem newLine = new PurchaseItem(selected, quantity);
            cart.add(newLine);
        }
        refreshCartDisplay();
        cartMessageLabel.setText("Added " + quantity + " x " + selected.getItem() + " to cart");
    }

    @FXML
    public void handleCheckout() {
        if (cart.size() == 0) {
            checkoutMessageLabel.setText("Cart is empty");
            return;
        }

        PurchaseItem[] cartArray = new PurchaseItem[cart.size()];
        for (int i = 0; i < cart.size(); i++) {
            cartArray[i] = (PurchaseItem) cart.get(i);
        }

        String validation = saleService.validateCart(cartArray);
        if (!validation.equals("OK")) {
            checkoutMessageLabel.setText(validation);
            return;
        }

        String saleId = "SALE" + saleCounter;
        saleCounter = saleCounter + 1;
        String timestamp = java.time.LocalDateTime.now().toString();

        Sale sale = saleService.checkout(cartArray, saleId, timestamp);

        if (sale == null) {
            checkoutMessageLabel.setText("Checkout failed, please try again");
        } else {
            SparePart[] currentInventory = new SparePart[sharedItems.size()];
            for (int i = 0; i < sharedItems.size(); i++) {
                currentInventory[i] = (SparePart) sharedItems.get(i);
            }
            storage.saveInventory(currentInventory, "inventory.txt");
            for (int i = 0; i < cartArray.length; i++) {
                PurchaseItem line = cartArray[i];
                storage.auditLog("CHECKOUT " + saleId, line.getItem().getCode(), line.getQuantity(), "audit_log.txt");
            }

            totalLabel.setText("Total: Rs." + sale.getTotal());
            checkoutMessageLabel.setText("Checkout successful! Sale ID: " + saleId);

            cart.clear();
            refreshCartDisplay();
            refreshAvailableDisplay();
            mainController.refreshDisplay();
        }
    }
}