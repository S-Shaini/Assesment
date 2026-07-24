package support;
import model.SparePart;
import java.io.FileWriter;
import java.io.IOException;

public class FileStorage {

    public void saveInventory(SparePart[] items, String filePath) {
        try {
            FileWriter myWriter = new FileWriter(filePath);

            for (int i = 0; i < items.length; i++) {
                SparePart item = items[i];
                String line = item.getCode() + "," + item.getItem() + "," + item.getBrand() + "," + item.getPrice() + "," + item.getQuantity() + "," + item.getCategory() + "," + item.getDate() + "," + item.getImage() + "," + item.getLowStockThreshold();
                myWriter.write(line);
                myWriter.write("\n");
            }

            myWriter.close();

        } catch (IOException e) {
            System.out.println("Error saving inventory file: " + e.getMessage());
        }
    }
    public void auditLog(String action, String itemCode, int quantity, String logFilePath) {
        try {
            FileWriter myWriter = new FileWriter(logFilePath, true);

            String timestamp = java.time.LocalDateTime.now().toString();
            String logLine = timestamp + " | " + action + " | " + itemCode + " | quantity: " + quantity;

            myWriter.write(logLine);
            myWriter.write("\n");

            myWriter.close();

        } catch (IOException e) {
            System.out.println("Error to audit log: " + e.getMessage());
        }
    }
}
