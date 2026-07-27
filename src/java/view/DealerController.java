package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import logic.Dealer;
import logic.DealerParser;
import logic.DealerService;

public class DealerController {

    @FXML private GridPane dealerGrid;

    private DealerParser dealerParser = new DealerParser();
    private DealerService dealerService = new DealerService();

    @FXML
    public void initialize() {
        loadDealers();
    }

    @FXML
    public void handleRefreshDealers() {
        loadDealers();
    }

    private void loadDealers() {
        Dealer[] allDealers = dealerParser.loadDealers("dealers_legacy.txt");
        Dealer[] randomFour = dealerService.randomDealers(allDealers, 4);
        Dealer[] sortedFour = dealerService.sortDealersByLocation(randomFour);

        String[][] table = new String[sortedFour.length + 1][4];
        table[0][0] = "Dealer Code";
        table[0][1] = "Company";
        table[0][2] = "Phone No";
        table[0][3] = "Location";

        for (int i = 0; i < sortedFour.length; i++) {
            Dealer d = sortedFour[i];
            table[i + 1][0] = d.getDealerCode();
            table[i + 1][1] = d.getCompany();
            table[i + 1][2] = d.getPhoneNo();
            table[i + 1][3] = d.getLocation();
        }

        dealerGrid.getChildren().clear();
        for (int row = 0; row < table.length; row++) {
            for (int col = 0; col < table[row].length; col++) {
                Label cell = new Label(table[row][col]);
                cell.setMinWidth(130);
                if (row == 0) {
                    cell.setStyle("-fx-font-weight: bold;");
                }
                dealerGrid.add(cell, col, row);
            }
        }
    }
}