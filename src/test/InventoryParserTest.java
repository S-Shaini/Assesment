package logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryParserTest {

    private InventoryParser parser = new InventoryParser();

    @Test
    public void splitData_handlesPipeDelimiter() {
        String[] values = parser.splitData("P002|TVS King Brake Pad|TVS|1250|8|Brakes|12/05/2023|brakepad.png");

        assertEquals(8, values.length);
        assertEquals("P002", values[0]);
        assertEquals("TVS King Brake Pad", values[1]);
        assertEquals("Brakes", values[5]);
    }

    @Test
    public void splitData_handlesSemicolonDelimiterAndSpacing() {
        String[] values = parser.splitData("P006 ; Headlight Bulb 12V ; ; Rs. 450 | 30 ; ELECTRICAL ; 2023/11/20 ; hl_bulb.jpg");


        assertEquals("P006", values[0]);
        assertEquals("Headlight Bulb 12V", values[1]);
        assertEquals("", values[2]);
        assertEquals("ELECTRICAL", values[5]);
    }

    @Test
    public void splitData_mergesDateFieldThatContainsAComma() {
        String[] values = parser.splitData("P007, 3-Wheeler Canopy Cover, Local, 8500.50, 5, BODYWORK, 15-Aug-2023, canopy.png");
        assertEquals("15-Aug-2023", values[6]);

        String[] withCommaInDate = parser.splitData("P003; 205/50-10 Tyre ; ; 6500.00; 24; Bodywork; Oct 15, 2023;");
        assertEquals(8, withCommaInDate.length);
        assertEquals("Oct 15, 2023", withCommaInDate[6]);
    }

    @Test
    public void textToInt_parsesWholeNumbers() {
        assertEquals(1250, parser.textToInt("1250"));
        assertEquals(0, parser.textToInt("0"));
    }

    @Test
    public void textToInt_rejectsNonDigitsAndEmptyText() {
        assertEquals(-1, parser.textToInt(""));
        assertEquals(-1, parser.textToInt("abc"));
        assertEquals(-1, parser.textToInt("12.5"));
    }

    @Test
    public void textToDouble_parsesDecimalAndWholeValues() {
        assertEquals(4500.00, parser.textToDouble("4500.00"), 0.0001);
        assertEquals(950.0, parser.textToDouble("950"), 0.0001);
    }

    @Test
    public void textToDouble_rejectsInvalidText() {
        assertEquals(-1, parser.textToDouble(""));
        assertEquals(-1, parser.textToDouble("abc"));
    }

    @Test
    public void createSparePart_buildsPartFromCleanValues() {
        String[] values = {"P001", "Bajaj 4-Stroke Piston", "Bajaj", "4500.00", "15", "Engine", "2023-10-12", "piston4s.jpg"};
        SparePart part = parser.createSparePart(values);

        assertNotNull(part);
        assertEquals("P001", part.getCode());
        assertEquals(4500.00, part.getPrice(), 0.0001);
        assertEquals(15, part.getQuantity());
        assertEquals("ENGINE", part.getCategory());
    }

    @Test
    public void createSparePart_stripsRsCurrencyPrefix() {
        String[] withDot = {"P004", "Spark Plug NGK", "NGK", "Rs850", "50", "electrical", "2024-01-05", "spark.jpg"};
        SparePart part = parser.createSparePart(withDot);

        assertNotNull(part);
        assertEquals(850.0, part.getPrice(), 0.0001);
        // Category capitalisation must be normalised so grouping/sorting works.
        assertEquals("ELECTRICAL", part.getCategory());
    }

    @Test
    public void createSparePart_missingBrandDefaultsToUnknownInsteadOfDroppingRecord() {
        // Matches legacy record P010, which has no brand between the delimiters.
        String[] values = {"P010", "Rear View Mirror", "", "800.00", "45", "Bodywork", "10/10/2023", "mirror.png"};
        SparePart part = parser.createSparePart(values);

        assertNotNull(part, "A missing brand should not cause the whole record to be dropped");
        assertEquals("Unknown", part.getBrand());
    }

    @Test
    public void createSparePart_missingNameIsRejected() {
        String[] values = {"P099", "", "Bajaj", "500", "10", "Engine", "2023-01-01", ""};
        assertNull(parser.createSparePart(values));
    }

    @Test
    public void createSparePart_invalidPriceIsRejected() {
        String[] values = {"P099", "Some Part", "Bajaj", "not-a-price", "10", "Engine", "2023-01-01", ""};
        assertNull(parser.createSparePart(values));
    }

    @Test
    public void createSparePart_missingDateDefaultsToNotFound() {
        String[] values = {"P099", "Some Part", "Bajaj", "500", "10", "Engine", "", ""};
        SparePart part = parser.createSparePart(values);

        assertNotNull(part);
        assertEquals("Not found", part.getDate());
    }

    @Test
    public void createSparePart_tooFewFieldsIsRejectedInsteadOfCrashing() {
        String[] tooShort = {"P011", "Only two fields"};
        assertDoesNotThrow(() -> parser.createSparePart(tooShort));
        assertNull(parser.createSparePart(tooShort));
    }

    @Test
    public void createSparePart_defaultThresholdIsSetByCategoryWhenNotProvided() {
        String[] engine = {"P020", "Some Engine Part", "Bajaj", "500", "10", "Engine", "2023-01-01", ""};
        assertEquals(4, parser.createSparePart(engine).getLowStockThreshold());

        String[] brakes = {"P021", "Some Brake Part", "TVS", "500", "10", "Brakes", "2023-01-01", ""};
        assertEquals(8, parser.createSparePart(brakes).getLowStockThreshold());
    }
}
