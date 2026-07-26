package logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DealerServiceTest {

    private DealerService service = new DealerService();

    private Dealer[] buildEightDealers() {
        return new Dealer[]{
                new Dealer("D101", "Sunil Motors", "0771234567", "Malabe"),
                new Dealer("D102", "Kaduwela Spares Hub", "0719876543", "Kaduwela"),
                new Dealer("D103", "Ranatunga Auto", "Not found", "Pittugala"),
                new Dealer("D104", "Maharagama Tuk Parts", "0705556666", "Maharagama"),
                new Dealer("D105", "Nimal & Sons", "0778889999", "Malabe"),
                new Dealer("D106", "Athurugiriya Auto", "0721112222", "Athurugiriya"),
                new Dealer("D107", "Koswatta Three-Wheelers", "Not found", "Koswatta"),
                new Dealer("D108", "Weliweriya Spares", "0764445555", "Weliweriya")
        };
    }

    @Test
    public void randomDealers_picksExactlyTheRequestedCount() {
        Dealer[] result = service.randomDealers(buildEightDealers(), 4);
        assertEquals(4, result.length);
    }

    @Test
    public void randomDealers_neverPicksTheSameDealerTwice() {

        for (int attempt = 0; attempt < 20; attempt++) {
            Dealer[] result = service.randomDealers(buildEightDealers(), 4);

            for (int i = 0; i < result.length; i++) {
                for (int j = i + 1; j < result.length; j++) {
                    assertNotEquals(result[i].getDealerCode(), result[j].getDealerCode(),
                            "The same dealer should not be selected twice in one draw");
                }
            }
        }
    }

    @Test
    public void randomDealers_returnsAllDealersWhenFewerExistThanRequested() {
        Dealer[] onlyTwo = {
                new Dealer("D201", "Only Dealer One", "000", "Colombo"),
                new Dealer("D202", "Only Dealer Two", "000", "Kandy")
        };

        Dealer[] result = service.randomDealers(onlyTwo, 4);
        assertEquals(2, result.length);
    }

    @Test
    public void sortDealersByLocation_sortsAlphabeticallyByLocation() {
        Dealer[] unsorted = {
                new Dealer("D1", "Company One", "000", "Weliweriya"),
                new Dealer("D2", "Company Two", "000", "Athurugiriya"),
                new Dealer("D3", "Company Three", "000", "Malabe"),
                new Dealer("D4", "Company Four", "000", "Kaduwela")
        };

        Dealer[] sorted = service.sortDealersByLocation(unsorted);

        assertEquals("Athurugiriya", sorted[0].getLocation());
        assertEquals("Kaduwela", sorted[1].getLocation());
        assertEquals("Malabe", sorted[2].getLocation());
        assertEquals("Weliweriya", sorted[3].getLocation());
    }

    @Test
    public void sortDealersByLocation_doesNotModifyTheOriginalArray() {
        Dealer[] unsorted = {
                new Dealer("D1", "Company One", "000", "Weliweriya"),
                new Dealer("D2", "Company Two", "000", "Athurugiriya")
        };

        service.sortDealersByLocation(unsorted);

        assertEquals("Weliweriya", unsorted[0].getLocation());
        assertEquals("Athurugiriya", unsorted[1].getLocation());
    }
}
