package logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SaleServiceTest {

    private SaleService service = new SaleService();

    private SparePart buildPart(String code, double price, int quantity, String category) {
        return new SparePart(code, "Test Item " + code, "Bajaj", price, quantity, category, "2023-01-01", "");
    }

    @Test
    public void isValidPurchase_rejectsZeroAndNegativeQuantities() {
        SparePart part = buildPart("P001", 100, 10, "ENGINE");

        assertFalse(service.isValidPurchase(part, 0));
        assertFalse(service.isValidPurchase(part, -1));
    }

    @Test
    public void isValidPurchase_rejectsQuantityAboveAvailableStock() {
        SparePart part = buildPart("P001", 100, 5, "ENGINE");

        assertFalse(service.isValidPurchase(part, 6));
        assertTrue(service.isValidPurchase(part, 5));
    }

    @Test
    public void validateCart_reportsEmptyCart() {
        PurchaseItem[] cart = {};
        assertEquals("Cart is empty", service.validateCart(cart));
    }

    @Test
    public void validateCart_reportsStockErrorWithDetails() {
        SparePart part = buildPart("P001", 100, 2, "ENGINE");
        PurchaseItem[] cart = {new PurchaseItem(part, 5)};

        String result = service.validateCart(cart);

        assertTrue(result.startsWith("Stock error"));
    }

    @Test
    public void validateCart_returnsOkWhenEveryLineHasEnoughStock() {
        SparePart part1 = buildPart("P001", 100, 10, "ENGINE");
        SparePart part2 = buildPart("P002", 200, 5, "ELECTRICAL");
        PurchaseItem[] cart = {new PurchaseItem(part1, 2), new PurchaseItem(part2, 1)};

        assertEquals("OK", service.validateCart(cart));
    }

    @Test
    public void calculateCartTotal_appliesFivePercentBulkDiscountAtThreeOrMoreUnits() {
        SparePart part = buildPart("P001", 100, 10, "ENGINE");
        PurchaseItem[] cart = {new PurchaseItem(part, 3)};
        assertEquals(285.0, service.calculateCartTotal(cart), 0.001);
    }

    @Test
    public void calculateCartTotal_noBulkDiscountBelowThreeUnits() {
        SparePart part = buildPart("P001", 100, 10, "ENGINE");
        PurchaseItem[] cart = {new PurchaseItem(part, 2)};
        assertEquals(200.0, service.calculateCartTotal(cart), 0.001);
    }

    @Test
    public void calculateCartTotal_appliesTenPercentSynergyDiscountForEngineAndElectrical() {
        SparePart enginePart = buildPart("P001", 1000, 1, "ENGINE");
        SparePart electricalPart = buildPart("P002", 500, 1, "ELECTRICAL");
        PurchaseItem[] cart = {new PurchaseItem(enginePart, 1), new PurchaseItem(electricalPart, 1)};
        assertEquals(1350.0, service.calculateCartTotal(cart), 0.001);
    }

    @Test
    public void calculateCartTotal_noSynergyDiscountWithoutBothCategories() {
        SparePart enginePart = buildPart("P001", 1000, 1, "ENGINE");
        SparePart brakesPart = buildPart("P003", 500, 1, "BRAKES");
        PurchaseItem[] cart = {new PurchaseItem(enginePart, 1), new PurchaseItem(brakesPart, 1)};
        assertEquals(1500.0, service.calculateCartTotal(cart), 0.001);
    }

    @Test
    public void calculateCartTotal_appliesBulkDiscountThenSynergyDiscountOnTop() {
        SparePart enginePart = buildPart("P001", 100, 3, "ENGINE");
        SparePart electricalPart = buildPart("P002", 100, 1, "ELECTRICAL"); // 100, no bulk
        PurchaseItem[] cart = {new PurchaseItem(enginePart, 3), new PurchaseItem(electricalPart, 1)};
        assertEquals(346.5, service.calculateCartTotal(cart), 0.001);
    }

    @Test
    public void checkout_deductsStockAndReturnsASaleForAValidCart() {
        SparePart part = buildPart("P001", 100, 10, "ENGINE");
        PurchaseItem[] cart = {new PurchaseItem(part, 4)};

        Sale sale = service.checkout(cart, "S001", "2026-07-26T10:00:00");

        assertNotNull(sale);
        assertEquals("S001", sale.getSaleIds());
        assertEquals(6, part.getQuantity(), "Stock should be reduced from 10 to 6 after checkout");
        assertEquals(380.0, sale.getTotal(), 0.001);
    }

    @Test
    public void checkout_returnsNullAndLeavesStockUntouchedForAnInvalidCart() {
        SparePart part = buildPart("P001", 100, 2, "ENGINE");
        PurchaseItem[] cart = {new PurchaseItem(part, 5)};

        Sale sale = service.checkout(cart, "S002", "2026-07-26T10:00:00");

        assertNull(sale);
        assertEquals(2, part.getQuantity(), "Stock must not change when checkout is rejected");
    }
}
