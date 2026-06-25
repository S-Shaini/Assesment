import java.util.Scanner;
public class MultiCriteriaSearch {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int code;
        String item;
        String brand;
        double price;
        int quantity;
        String Parts;
        int date;
        String image;
        int choice=0;
        int filterOptions=0;
        while(true){
            System.out.println("Choose atleast 3 for your requirement");
            System.out.println("1.Code");
            System.out.println("2.Item");
            System.out.println("3.Brand");
            System.out.println("4.Price");
            System.out.println("5.Quantity");
            System.out.println("6.Parts");
            System.out.println("7.Date");
            System.out.println("8.Image");
            System.out.println("9.Choose options");
            System.out.println("Enter your choice");
            choice = input.nextInt();
            input.nextLine();
            if(choice==9){
                if(filterOptions >= 3){
                    System.out.println("Valid options.It's processing now");
                    break;
                }else{
                    System.out.println("Invalid options. Choose atleast 3");
                    continue;
                }
            }
            switch(choice) {
                case 1:
                    System.out.println("Enter the code:");
                    code = input.nextInt();
                    input.nextLine();
                    filterOptions++;
                    break;
                case 2:
                    System.out.println("Enter the item:");
                    item = input.nextLine();
                    filterOptions++;
                    break;
                case 3:
                    System.out.println("Enter the brand:");
                    brand = input.nextLine();
                    filterOptions++;
                    break;
                case 4:
                    System.out.println("Enter the price:");
                    price = input.nextDouble();
                    input.nextLine();
                    filterOptions++;
                    break;
                case 5:
                    System.out.println("Enter the quantity:");
                    quantity = input.nextInt();
                    input.nextLine();
                    filterOptions++;
                    break;
                case 6:
                    System.out.println("Enter the parts:");
                    Parts = input.nextLine();
                    filterOptions++;
                    break;
                case 7:
                    System.out.println("Enter the date:");
                    date = input.nextInt();
                    input.nextLine();
                    filterOptions++;
                    break;
                case 8:
                    System.out.println("Enter the image:");
                    image = input.nextLine();
                    filterOptions++;

                    break;
                default:
                    System.out.println("Invalid choice. Choose atleast 3");
            }
        }
    System.out.println("Processing Data");
    }
}
