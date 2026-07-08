import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        //LowMonitoringStock
        System.out.println("Enter threshold value: ");
        while (!s.hasNextInt()) {
            System.out.println("Invalid.It's not a Integer!");
            s.nextLine();
        }
        int threshold = s.nextInt();
        LowStockMonitoring stock = new LowStockMonitoring(threshold);
        System.out.println("Enter quantity: ");
        while (!s.hasNextInt()) {
            System.out.println("Invalid.It's not a Integer!");
            s.nextLine();
        }
        int quantity = s.nextInt();
        String result = stock.stockStatus(quantity);
        System.out.println("Threshold value: " + stock.getThresholdValue());
        System.out.println("Quantity value: " + quantity);
        System.out.println("Result: " + result);


        //Multicriteria
        int code = 0;
        String item = "";
        String brand = "";
        double price = 0.0;
        String category = "";
        int date = 0;
        int choice = 0;
        int filterOptions = 0;
        boolean useCode = false, useItem = false, useBrand = false, usePrice = false, useQuantity = false, useCategory = false, useDate = false;
        while (true) {
            System.out.println("Choose atleast 3 for your requirement");
            System.out.println("1.Code");
            System.out.println("2.Item");
            System.out.println("3.Brand");
            System.out.println("4.Price");
            System.out.println("5.Quantity");
            System.out.println("6.Category");
            System.out.println("7.Date");
            System.out.println("8.Choose options");
            System.out.println("Enter your choice:");
            choice = s.nextInt();
            s.nextLine();
            if (choice == 9) {
                if (filterOptions >= 3) {
                    System.out.println("Valid options.It's processing now");
                    break;
                } else {
                    System.out.println("Invalid options. Choose atleast 3");
                    continue;
                }
            }
            switch (choice) {
                case 1:
                    System.out.println("Enter the code:");
                    code = s.nextInt();
                    s.nextLine();
                    if (!useCode) {
                        useCode = true;
                        filterOptions++;
                    }
                    break;
                case 2:
                    System.out.println("Enter the item:");
                    item = s.nextLine();
                    if (!useItem) {
                        useItem = true;
                        filterOptions++;
                    }
                    break;
                case 3:
                    System.out.println("Enter the brand:");
                    brand = s.nextLine();
                    if (!useBrand) {
                        useBrand = true;
                        filterOptions++;
                    }
                    break;
                case 4:
                    System.out.println("Enter the price:");
                    price = s.nextDouble();
                    s.nextLine();
                    if (!usePrice) {
                        usePrice = true;
                        filterOptions++;
                    }
                    break;
                case 5:
                    System.out.println("Enter the quantity:");
                    quantity = s.nextInt();
                    s.nextLine();
                    if (!useQuantity) {
                        useQuantity = true;
                        filterOptions++;
                    }
                    break;
                case 6:
                    System.out.println("Enter the category:");
                    category = s.nextLine();
                    if (!useCategory) {
                        useCategory = true;
                        filterOptions++;
                    }
                    break;
                case 7:
                    System.out.println("Enter the date:");
                    date = s.nextInt();
                    s.nextLine();
                    if (!useDate) {
                        useDate = true;
                        filterOptions++;
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Choose atleast 3");
            }
        }
        System.out.println("Processing Data");
        s.close();
    }
}

