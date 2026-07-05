import java.util.Scanner;
public class DDP {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String line=s.nextLine();
        String[]fields = line.split("[,;|]", -1);
        if(fields.length < 8 ) {
            System.out.print("Invalid,There is an error");
            return;
        }
        String codeField = fields[0];
        String itemField=fields[1];
        String brandField=fields[2];
        String priceField=fields[3];
        String quantityField=fields[4];
        String categoryField=fields[5];
        String dateField=fields[6];
        String imageField=fields[7];

            if(codeField.isEmpty()){
                System.out.print("codeField is empty");
             return;}
            if(itemField.isEmpty()){
                System.out.print("itemField is empty");
             return;}
            if(brandField.isEmpty()){
                System.out.print("brandField is empty");
            return;}
            if(priceField.isEmpty()){
                System.out.print("priceField is empty");
            return;}
            if(quantityField.isEmpty()){
                System.out.print("quantityField is empty");
             return;}
            if(categoryField.isEmpty()){
                System.out.print("categoryField is empty");
            return;}
            if(dateField.isEmpty()){
                System.out.print("dateField is empty");
            return;}

            if(imageField.isEmpty()){
                System.out.print("imageField is empty");
             return;}



        }
    }

