package view;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import logic.SparePart;
import logic.PurchaseItem;
import logic.Sale;
import logic.InventoryParser;
import logic.SaleService;
import logic.FileStorage;

public class CheckoutController {

    @FXML private TableView availableTable;
    @FXML private TableColumn availCodeCol;
    @FXML private TableColumn availNameCol;
    @FXML private TableColumn availQuantityCol;
    @FXML private TableColumn availPriceCol;

    @FXML private TextField quantityField;
    @FXML private Label cartMessageLabel;

    @FXML private TableView cartTable;
    @FXML private TableColumn cartCodeCol;
    @FXML private TableColumn cartNameCol;
    @FXML private TableColumn cartQuantityCol;

    @FXML private Label totalLabel;
    @FXML private Label checkoutMessageLabel;

    private InventoryParser parser = new InventoryParser();
    private SaleService saleService = new SaleService();
    private FileStorage storage = new FileStorage();

    private SparePart[] allParts;
    private ObservableList cartData = FXCollections.observableArrayList();
    private int saleCounter = 1;

    @FXML
    public void initialize() {
        availCodeCol.setCellValueFactory(new PropertyValueFactory("code"));
        availNameCol.setCellValueFactory(new PropertyValueFactory("item"));
        availQuantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
        availPriceCol.setCellValueFactory(new PropertyValueFactory("price"));

        allParts = parser.loadInventory("inventory.txt");
        ObservableList availData = FXCollections.observableArrayList();
        for (int i = 0; i < allParts.length; i++) {
            availData.add(allParts[i]);
        }
        availableTable.setItems(availData);

        cartCodeCol.setCellValueFactory(new PropertyValueFactory("code"));
        cartNameCol.setCellValueFactory(new PropertyValueFactory("item"));
        cartQuantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
        cartTable.setItems(cartData);
    }

    @FXML
    public void handleAddToCart() {
        SparePart selected = (SparePart) availableTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            cartMessageLabel.setText("Select a part first");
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
        for (int i = 0; i < cartData.size(); i++) {
            PurchaseItem line = (PurchaseItem) cartData.get(i);
            if (line.getItem().getCode().equals(selected.getCode())) {
                alreadyInCart = line.getQuantity();
                existingLine = line;
            }
        }

        if (quantity > selected.getQuantity()) {
            cartMessageLabel.setText("Not found - only " + selected.getQuantity() + " available");
            return;
        }

        PurchaseItem newLine = new PurchaseItem(selected, quantity);
        cartData.add(newLine);
        cartMessageLabel.setText("Added " + quantity + " x " + selected.getItem() + " to cart");
    }

    @FXML
    public void handleCheckout() {
        if (cartData.size() == 0) {
            checkoutMessageLabel.setText("Cart is empty");
            return;
        }

        PurchaseItem[] cart = new PurchaseItem[cartData.size()];
        for (int i = 0; i < cartData.size(); i++) {
            cart[i] = (PurchaseItem) cartData.get(i);
        }

        String validation = saleService.validateCart(cart);
        if (!validation.equals("OK")) {
            checkoutMessageLabel.setText(validation);
            return;
        }

        String saleId = "SALE" + saleCounter;
        saleCounter = saleCounter + 1;
        String timestamp = java.time.LocalDateTime.now().toString();

        Sale sale = saleService.checkout(cart, saleId, timestamp);

        if (sale == null) {
            checkoutMessageLabel.setText("Checkout failed ,please try again");
        } else {
            storage.saveInventory(allParts, "inventory.txt");
            storage.auditLog("CHECKOUT", saleId, cart.length, "audit_log.txt");

            totalLabel.setText("Total: Rs." + sale.getTotal());
            checkoutMessageLabel.setText("Checkout successful! Sale ID: " + saleId);

            cartData.clear();
        }
    }
}
