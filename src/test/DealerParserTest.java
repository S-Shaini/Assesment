package logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DealerParserTest {

    private DealerParser parser = new DealerParser();

    @Test
    public void splitData_handlesPipeDelimiter() {
        String[] values = parser.splitData("D102|Kaduwela Spares Hub|0719876543|Kaduwela");

        assertEquals(4, values.length);
        assertEquals("D102", values[0]);
        assertEquals("Kaduwela Spares Hub", values[1]);
        assertEquals("Kaduwela", values[3]);
    }

    @Test
    public void splitData_handlesSemicolonDelimiterWithMissingPhone() {
        String[] values = parser.splitData("D103; Ranatunga Auto; ; Pittugala");

        assertEquals(4, values.length);
        assertEquals("D103", values[0]);
        assertEquals("Ranatunga Auto", values[1]);
        assertEquals("", values[2]);
        assertEquals("Pittugala", values[3]);
    }

    @Test
    public void createDealers_missingPhoneDefaultsToNotFound() {
        String[] values = {"D103", "Ranatunga Auto", "", "Pittugala"};
        Dealer dealer = parser.createDealers(values);

        assertNotNull(dealer);
        assertEquals("Not found", dealer.getPhoneNo());
    }

    @Test
    public void createDealers_missingCompanyDefaultsToNotFound() {
        String[] values = {"D107", "", "", "Koswatta"};
        Dealer dealer = parser.createDealers(values);

        assertNotNull(dealer);
        assertEquals("Not found", dealer.getCompany());
    }

    @Test
    public void createDealers_missingCodeIsRejected() {
        String[] values = {"", "Some Company", "0770000000", "Malabe"};
        assertNull(parser.createDealers(values));
    }

    @Test
    public void createDealers_tooFewFieldsIsRejectedInsteadOfCrashing() {
        String[] tooShort = {"D999", "Only two fields"};
        assertDoesNotThrow(() -> parser.createDealers(tooShort));
        assertNull(parser.createDealers(tooShort));
    }

    @Test
    public void createDealers_nullValuesIsRejectedInsteadOfCrashing() {
        assertDoesNotThrow(() -> parser.createDealers(null));
        assertNull(parser.createDealers(null));
    }

    @Test
    public void loadDealers_missingFileReturnsEmptyArrayInsteadOfCrashing() {
        Dealer[] result = parser.loadDealers("this_file_does_not_exist_12345.txt");

        assertNotNull(result);
        assertEquals(0, result.length);
    }
}
