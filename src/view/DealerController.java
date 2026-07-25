package view;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Dealer;
import dataparser.DealerParser;
import service.DealerService;

public class DealerController {

    @FXML private TableView dealerTable;
    @FXML private TableColumn dealerCodeCol;
    @FXML private TableColumn companyCol;
    @FXML private TableColumn phoneCol;
    @FXML private TableColumn locationCol;

    @FXML
    public void initialize() {
        dealerCodeCol.setCellValueFactory(new PropertyValueFactory("dealerCode"));
        companyCol.setCellValueFactory(new PropertyValueFactory("company"));
        phoneCol.setCellValueFactory(new PropertyValueFactory("phoneNo"));
        locationCol.setCellValueFactory(new PropertyValueFactory("location"));

        DealerParser dealerParser = new DealerParser();
        Dealer[] allDealers = dealerParser.loadDealers("dealer.txt");

        DealerService dealerService = new DealerService();
        Dealer[] randomFour = dealerService.randomDealers(allDealers, 4);
        Dealer[] sortedFour = dealerService.sortDealersByLocation(randomFour);

        ObservableList dealerData = FXCollections.observableArrayList();
        for (int i = 0; i < sortedFour.length; i++) {
            dealerData.add(sortedFour[i]);
        }
        dealerTable.setItems(dealerData);
    }
}
