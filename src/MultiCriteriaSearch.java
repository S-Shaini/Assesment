import java.util.Scanner;
public class MultiCriteriaSearch {
    public static boolean Criteria(int code, String item, String brand,
    double price, int quantity, String category, int date,
    boolean matchCode,int finalCode,boolean matchItem,String finalItem,boolean matchBrand,String finalBrand, boolean matchPrice,double finalPrice,boolean matchQuantity,int finalQuantity,boolean matchCategory,String finalCategory,boolean matchDate,int finalDate){
    if(matchCode && code != finalCode)
        return false;
    if(matchItem && !item.equals(finalItem))
        return false;
    if(matchBrand && !brand.equals(finalBrand))
        return false;
    if(matchPrice && price != finalPrice)
        return false;
    if(matchQuantity && quantity != finalQuantity)
        return false;
    if(matchCategory && !category.equals(finalCategory))
        return false;
    if(matchDate && date != finalDate)
        return false;
    return true;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int code;
        String item;
        String brand;
        double price;
        int quantity;
        String category;
        int date;
        int choice=0;
        int filterOptions=0;
        boolean useCode=false,useItem=false,useBrand=false,usePrice=false,useQuantity=false,useCategory=false,useDate=false;
        while(true){
            System.out.println("Choose atleast 3 for your requirement");
            System.out.println("1.Code");
            System.out.println("2.Item");
            System.out.println("3.Brand");
            System.out.println("4.Price");
            System.out.println("5.Quantity");
            System.out.println("6.Category");
            System.out.println("7.Date");
            System.out.println("8.Choose options");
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
                    useCode=true;
                    break;
                case 2:
                    System.out.println("Enter the item:");
                    item = input.nextLine();
                    filterOptions++;
                    useItem=true;
                    break;
                case 3:
                    System.out.println("Enter the brand:");
                    brand = input.nextLine();
                    filterOptions++;
                    useBrand=true;
                    break;
                case 4:
                    System.out.println("Enter the price:");
                    price = input.nextDouble();
                    input.nextLine();
                    filterOptions++;
                    usePrice=true;
                    break;
                case 5:
                    System.out.println("Enter the quantity:");
                    quantity = input.nextInt();
                    input.nextLine();
                    filterOptions++;
                    useQuantity=true;
                    break;
                case 6:
                    System.out.println("Enter the category:");
                    category = input.nextLine();
                    filterOptions++;
                    useCategory=true;
                    break;
                case 7:
                    System.out.println("Enter the date:");
                    date = input.nextInt();
                    input.nextLine();
                    filterOptions++;
                    useDate=true;
                    break;
                default:
                    System.out.println("Invalid choice. Choose atleast 3");
            }
        }
    System.out.println("Processing Data");
    }
}
