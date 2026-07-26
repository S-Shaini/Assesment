package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import logic.Dealer;
import logic.DealerParser;
import logic.DealerService;

public class DealerController {

    @FXML private TextArea dealerArea;

    @FXML
    public void initialize() {
        DealerParser dealerParser = new DealerParser();
        Dealer[] allDealers = dealerParser.loadDealers("dealers_legacy.txt");

        DealerService dealerService = new DealerService();
        Dealer[] randomFour = dealerService.randomDealers(allDealers, 4);
        Dealer[] sortedFour = dealerService.sortDealersByLocation(randomFour);

        String text = "Code | Company | Phone | Location\n";
        for (int i = 0; i < sortedFour.length; i++) {
            Dealer d = sortedFour[i];
            text = text + d.getDealerCode() + " | " + d.getCompany() + " | "
                    + d.getPhoneNo() + " | " + d.getLocation() + "\n";
        }
        dealerArea.setText(text);
    }
}
