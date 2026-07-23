package service;
import model.SparePart;
import model.PurchaseItem;
import model.Sale;

public class SaleService {

    public boolean isValidPurchase(SparePart part, int quantity) {
        if (quantity <= 0) {
            return false;
        }
        if (quantity > part.getQuantity()) {
            return false;
        }
        return true;
    }

    public String validateCart(PurchaseItem[] cart) {
        if (cart.length == 0) {
            return "Cart is empty";
        }

        for (int i = 0; i < cart.length; i++) {
            PurchaseItem line = cart[i];
            SparePart part = line.getItem();
            int quantity = line.getQuantity();

            if (!isValidPurchase(part, quantity)) {
                return "Stock error: " + part.getItem() + " needs " + quantity + " but only " + part.getQuantity() + " available";
            }
        }

        return "OK";
    }
    public double calculateCartTotal(PurchaseItem[] cart) {
        double cartTotal = 0;
        boolean hasEngine = false;
        boolean hasElectrical = false;

        for (int i = 0; i < cart.length; i++) {
            SparePart part = cart[i].getItem();
            int quantity = cart[i].getQuantity();
            double subtotal = part.getPrice() * quantity;

            if (quantity >= 3) {
                double bulkDiscount = subtotal * 0.05;
                subtotal = subtotal - bulkDiscount;
            }

            if (part.getCategory().equals("ENGINE")) {
                hasEngine = true;
            }
            if (part.getCategory().equals("ELECTRICAL")) {
                hasElectrical = true;
            }

            cartTotal = cartTotal + subtotal;
        }

        if (hasEngine && hasElectrical) {
            double synergyDiscount = cartTotal * 0.10;
            cartTotal = cartTotal - synergyDiscount;
        }

        return cartTotal;
    }
    public Sale checkout(PurchaseItem[] cart, String saleId, String timestamp) {
        String validation = validateCart(cart);
        if (!validation.equals("OK")) {
            return null;
        }

        for (int i = 0; i < cart.length; i++) {
            SparePart part = cart[i].getItem();
            int quantity = cart[i].getQuantity();
            int newQuantity = part.getQuantity() - quantity;
            part.setQuantity(newQuantity);
        }

        double total = calculateCartTotal(cart);
        Sale sale = new Sale(saleId, cart, total, timestamp);
        return sale;
    }
}
