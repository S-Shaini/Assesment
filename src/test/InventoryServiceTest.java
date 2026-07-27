package logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryServiceTest {

    private InventoryService service = new InventoryService();

    private SparePart buildPart(String code, String item, double price, int quantity, String category, int threshold) {
        SparePart part = new SparePart(code, item, "Bajaj", price, quantity, category, "2023-01-01", "");
        part.setLowStockThreshold(threshold);
        return part;
    }

    @Test
    public void getLowStockItems_returnsOnlyItemsBelowTheirThreshold() {
        SparePart[] items = {
                buildPart("P001", "Piston", 500, 2, "ENGINE", 4),   // below threshold: low stock
                buildPart("P002", "Brake Pad", 300, 8, "BRAKES", 8), // equal to threshold: NOT low stock
                buildPart("P003", "Tyre", 1000, 30, "BODYWORK", 15)  // above threshold: not low stock
        };

        SparePart[] result = service.getLowStockItems(items);

        assertEquals(1, result.length);
        assertEquals("P001", result[0].getCode());
    }

    @Test
    public void isDuplicateCode_matchesRegardlessOfCase() {
        SparePart[] items = {buildPart("P001", "Piston", 500, 10, "ENGINE", 4)};

        assertTrue(service.isDuplicateCode(items, "p001"));
        assertFalse(service.isDuplicateCode(items, "P099"));
    }

    @Test
    public void searchItems_combinesCategoryPriceRangeAndKeyword() {
        // At least three filters applied together: category, price range, and keyword.
        SparePart[] items = {
                buildPart("P001", "Bajaj Piston", 4500, 15, "ENGINE", 4),
                buildPart("P002", "TVS Brake Pad", 1250, 8, "BRAKES", 8),
                buildPart("P003", "Bajaj Clutch Cable", 950, 12, "ENGINE", 4),
                buildPart("P004", "NGK Spark Plug", 850, 50, "ELECTRICAL", 10)
        };

        SparePart[] result = service.searchItems(items, "ENGINE", 900, 5000, "bajaj");

        assertEquals(2, result.length);
    }

    @Test
    public void searchItems_ignoresCategoryAndKeywordWhenBlank() {
        SparePart[] items = {
                buildPart("P001", "Bajaj Piston", 4500, 15, "ENGINE", 4),
                buildPart("P002", "TVS Brake Pad", 1250, 8, "BRAKES", 8)
        };

        SparePart[] result = service.searchItems(items, "", 0, 999999, "");
        assertEquals(2, result.length);
    }

    @Test
    public void searchItems_priceRangeIsInclusiveAtTheBoundaries() {
        SparePart[] items = {buildPart("P001", "Boundary Part", 1000, 10, "ENGINE", 4)};

        assertEquals(1, service.searchItems(items, "", 1000, 1000, "").length);
        assertEquals(0, service.searchItems(items, "", 1001, 2000, "").length);
    }

    @Test
    public void stockStatus_reportsLowStockInStockAndInvalidCorrectly() {
        assertEquals("Low stock", service.stockStatus(buildPart("P001", "X", 100, 2, "ENGINE", 4)));
        assertEquals("In stock", service.stockStatus(buildPart("P002", "X", 100, 10, "ENGINE", 4)));

        SparePart negativeQuantity = buildPart("P003", "X", 100, -1, "ENGINE", 4);
        assertEquals("Invalid data", service.stockStatus(negativeQuantity));
    }

    @Test
    public void sortItems_groupsByCategoryThenOrdersByCodeAscending() {
        SparePart[] unsorted = {
                buildPart("P009", "Ignition Coil", 2200, 18, "ELECTRICAL", 10),
                buildPart("P001", "Piston", 4500, 15, "ENGINE", 4),
                buildPart("P007", "Canopy Cover", 8500, 5, "BODYWORK", 15),
                buildPart("P002", "Brake Pad", 1250, 8, "BRAKES", 8),
                buildPart("P005", "Clutch Cable", 950, 12, "ENGINE", 4),
                buildPart("P003", "Tyre", 6500, 24, "BODYWORK", 15)
        };

        SparePart[] sorted = service.sortItems(unsorted);

        assertEquals("BODYWORK", sorted[0].getCategory());
        assertEquals("P003", sorted[0].getCode());
        assertEquals("BODYWORK", sorted[1].getCategory());
        assertEquals("P007", sorted[1].getCode());

        assertEquals("BRAKES", sorted[2].getCategory());
        assertEquals("ELECTRICAL", sorted[3].getCategory());

        assertEquals("ENGINE", sorted[4].getCategory());
        assertEquals("P001", sorted[4].getCode());
        assertEquals("ENGINE", sorted[5].getCategory());
        assertEquals("P005", sorted[5].getCode());
    }

    @Test
    public void sortItems_doesNotModifyTheOriginalArray() {
        SparePart[] unsorted = {
                buildPart("P009", "Ignition Coil", 2200, 18, "ELECTRICAL", 10),
                buildPart("P001", "Piston", 4500, 15, "ENGINE", 4)
        };

        service.sortItems(unsorted);

        assertEquals("P009", unsorted[0].getCode());
        assertEquals("P001", unsorted[1].getCode());
    }
}
