import java.util.Scanner;
public class DiscountLogic {
    public static double totalDiscount(double price,int quantity,boolean hasEnginepart,boolean hasElectricalpart){
        if(quantity<=0){
            return "Quantity can't be zero or negative";
        }
    }
    public static void main(String[] args) {
        int quantity;
        boolean hasEnginepart = false;
        boolean hasElectricalpart = false;
        double cartTotal = 0;
        double subTotal = 0;
        int count = 0;
        Scanner s = new Scanner(System.in);
        int unit=s.nextInt();
        System.out.println("Enter quantity: ");
        while (!s.hasNextInt()){
            System.out.println("Invalid.It's not a Integer!");
            s.nextLine();
        }

        if (count == 0) {
            System.out.println("Invalid. It can't be zero");
            return;

            if (quantity > 3){
                System.out.println("You have got 5% bulk discount");
                double bulkdiscount = subTotal * 0.05;
                subTotal = subTotal - bulkdiscount;
                System.out.println("Your final subtotal value is: " + subTotal);
            }
            while (hasEnginepart || hasElectricalpart) {
                System.out.print("You have got 10% synergy discount");
                double synergydiscount = cartTotal * 0.1;
                cartTotal = cartTotal - synergydiscount;
                System.out.println("Your final carttotal value is: " + cartTotal);

            }
        }
    }
}
