import java.util.Scanner;
public class LowStockMonitoring {
    public static String stockStatus(int threshold, int quantity) {
        if (threshold < 0 || quantity < 0) {
            return "It can't be a negative number";
        } else {
            if (quantity < threshold) {
                return "Low stock";
            } else {
                return "High stock";
            }
        }
    }
        public static void main(String[]args) {
            Scanner s = new Scanner(System.in);
            System.out.println("Enter threshold value: ");
            while (!s.hasNextInt()) {
                System.out.println("Invalid.It's not a Integer!");
                s.nextLine();
            }
            int threshold = s.nextInt();
            System.out.println("Enter quantity: ");
            while (!s.hasNextInt()) {
                System.out.println("Invalid.It's not a Integer!");
                s.nextLine();
            }
            int quantity = s.nextInt();

            String result = stockStatus(threshold, quantity);
            System.out.println(result);
            s.close();
        }
    }

