import java.util.Scanner;
public class ADU {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int code;
        String itemName;
        String brand;
        double price;
        int quantity;
        String Parts;
        int date;
        String image;
        System.out.println("Access anything you want");
        while(true) {
            System.out.println("1.Add parts");
            System.out.println("2.Update parts");
            System.out.println("3.Deleted parts");
            int choice = s.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Enter the item code:");
                    System.out.println("Enter the item name:");
                    System.out.println("Enter the item brand:");
                    System.out.println("Enter the item price:");
                    System.out.println("Enter the item quantity:");
                    System.out.println("Enter the item Parts:");
                    System.out.println("Enter the item date:");
                    System.out.println("Enter the item image:");
                    code = s.nextInt();
                    itemName = s.nextLine();
                    brand = s.nextLine();
                    price = s.nextDouble();
                    quantity = s.nextInt();
                    date = s.nextInt();
                    image = s.nextLine();
                    Parts = s.nextLine();
                    System.out.println("Item added successfully ");
                    break;
                    case 2:
                        System.out.println("Enter the item code:");
                        System.out.println("Enter the item name:");
                        System.out.println("Enter the item brand:");
                        System.out.println("Enter the item price:");
                        System.out.println("Enter the item quantity:");
                        System.out.println("Enter the item Parts:");
                        System.out.println("Enter the item date:");
                        System.out.println("Enter the item image:");
                        code = s.nextInt();
                        itemName = s.nextLine();
                        brand = s.nextLine();
                        price = s.nextDouble();
                        quantity = s.nextInt();
                        date = s.nextInt();
                        image = s.nextLine();
                        Parts = s.nextLine();
                        System.out.println("Item updated successfully");
                        break;
                        case 3:
                            System.out.println("Enter the item code:");
                            code = s.nextInt();
                            System.out.println("Item deleted successfully ");


            }
        }
    }
}
