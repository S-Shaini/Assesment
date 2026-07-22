package dataparser;
import model.SparePart;
public class Inventory {
    public String[] splitData(String data) {
        int totalComma= 0;
        int totalPipe = 0;
        int totalSemi = 0;
        for (int i = 0; i < data.length(); i++) {
            char cha = data.charAt(i);
            if (cha == ',') {
                totalComma++;
            } else if (cha == '|') {
                totalPipe++;
            } else if (cha == ';')
                totalSemi++;
        }
        if (totalPipe > totalComma && totalPipe > totalSemi) {
            return data.split("\\|",-1);
        } else if (totalSemi > totalComma && totalSemi > totalPipe) {
            return data.split(";",-1);
        }else {
            return data.split(",",-1);
        }

    }
    public SparePart createSparePart(String[] values) {
        String code = values[0].trim();
        String name = values[1].trim();
        String brand = values[2].trim();

        String price = values[3].trim();
        price = price.replace("Rs.", "");
        price = price.replace("Rs", "");
        price = price.trim();
        double finalPrice = Double.parseDouble(price);

        String quantity = values[4].trim();
        int finalQuantity = Integer.parseInt(quantity);

        String category = values[5].trim();
        category = category.toUpperCase();

        String date = values[6].trim();

        String image = "";
        if (values.length > 7) {
            image = values[7].trim();
        }

        SparePart item = new SparePart(code, name, brand, finalPrice, finalQuantity, category, date, image);
        return item;
    }
}

