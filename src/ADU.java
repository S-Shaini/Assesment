import java.util.Scanner;
public class ADU {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int code;
        String itemName;
        String brand;
        double price;
        int quantity;
        String category;
        int date;
        String image;
        System.out.println("Access anything you want");
        while(true) {
            System.out.println("1.Add parts");
            System.out.println("2.Update parts");
            System.out.println("3.Deleted parts");
            System.out.println("4.Exit");
            int choice = s.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Enter the item code:");
                    code = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter the item name:");
                    itemName = s.nextLine();

                    System.out.println("Enter the item brand:");
                    brand = s.nextLine();

                    System.out.println("Enter the item price:");
                    price = s.nextDouble();
                    s.nextLine();
                    System.out.println("Enter the item quantity:");
                    quantity = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter the item category:");
                    category = s.nextLine();

                    System.out.println("Enter the item date:");
                    date = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter the item image:");
                    image = s.nextLine();

                    System.out.println("Item added successfully ");
                    break;
                case 2:
                    System.out.println("Enter the item code:");
                    code = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter the item name:");
                    itemName = s.nextLine();

                    System.out.println("Enter the item brand:");
                    brand = s.nextLine();

                    System.out.println("Enter the item price:");
                    price = s.nextDouble();
                    s.nextLine();
                    System.out.println("Enter the item quantity:");
                    quantity = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter the item category:");
                    category = s.nextLine();

                    System.out.println("Enter the item date:");
                    date = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter the item image:");
                    image = s.nextLine();

                    System.out.println("Item updated successfully");
                    break;
                case 3:
                    System.out.println("Enter the item code:");
                    code = s.nextInt();
                    s.nextLine();
                    System.out.println("Item deleted successfully ");
                    break;
                case 4:
                    System.out.println("Exit");
                    s.close();
                    break;
                default:
                    System.out.println("Invalid input");
                    break;


            }
        }
    }
}
