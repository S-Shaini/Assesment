package view;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
import model.SparePart;
import dataparser.InventoryParser;
import service.InventoryService;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TableView table = new TableView();

        TableColumn codeCol = new TableColumn("Code");
        codeCol.setCellValueFactory(new PropertyValueFactory("code"));

        TableColumn nameCol = new TableColumn("Item");
        nameCol.setCellValueFactory(new PropertyValueFactory("item"));

        TableColumn categoryCol = new TableColumn("Category");
        categoryCol.setCellValueFactory(new PropertyValueFactory("category"));

        TableColumn quantityCol = new TableColumn("Quantity");
        quantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));

        TableColumn priceCol = new TableColumn("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory("price"));

        table.getColumns().add(codeCol);
        table.getColumns().add(nameCol);
        table.getColumns().add(categoryCol);
        table.getColumns().add(quantityCol);
        table.getColumns().add(priceCol);

        InventoryParser parser = new InventoryParser();
        SparePart[] allItems = parser.loadInventory("inventory.txt");

        InventoryService service = new InventoryService();
        SparePart[] sortedItems = service.sortItems(allItems);

        ObservableList tableData = FXCollections.observableArrayList();
        for (int i = 0; i < sortedItems.length; i++) {
            tableData.add(sortedItems[i]);
        }
        table.setItems(tableData);

        double totalValue = 0;
        for (int i = 0; i < sortedItems.length; i++) {
            totalValue = totalValue + (sortedItems[i].getPrice() * sortedItems[i].getQuantity());
        }

        Label totalLabel = new Label("Total parts: " + sortedItems.length + "   |   Total inventory value: Rs." + totalValue);

        BorderPane layout = new BorderPane();
        layout.setCenter(table);
        layout.setBottom(totalLabel);

        Button addButton = new Button("Add Part");
        layout.setTop(addButton);

        Scene scene = new Scene(layout, 700, 430);
        primaryStage.setTitle("Malabe Spares Depot");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}