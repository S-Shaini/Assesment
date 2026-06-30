import java.util.Scanner;
public class LowStockMonitoring {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter value: ");
        while (!s.hasNextInt()){
            System.out.println("Invalid.It's not a Intger!");
            s.nextLine();
        }
        int quantity = s.nextInt();
        System.out.println("Enter threshold value: ");
        while (!s.hasNextInt()){
            System.out.println("Invalid.It's not a Intger!");
            s.nextLine();
        }
        int threshold = s.nextInt();
        if(threshold<0 || quantity<0){
            System.out.println("It can't be a negative number");
        }else {
                if (quantity < threshold) {
                    System.out.println("Low stock");
                } else {
                    System.out.println("High stock");
                }
            }
        s.close();
    }
}
