public class MultiCriteriaSearch {
    private int code;
    private String item;
    private String brand;
    private double price;
    private int quantity;
    private String category;
    private int date;

    public MultiCriteriaSearch(int code, String item, String brand, double price, int quantity, String category, int date) {
        this.code = code;
        this.item = item;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.date = date;
    }

    public boolean Criteria(boolean matchCode, int finalCode, boolean matchItem, String finalItem, boolean matchBrand, String finalBrand, boolean matchPrice, double finalPrice, boolean matchQuantity, int finalQuantity, boolean matchCategory, String finalCategory, boolean matchDate, int finalDate) {
        if (matchCode && code != finalCode) {
            return false;
        }
        if (matchItem && !item.equals(finalItem)) {
            return false;
        }
        if (matchBrand && !brand.equals(finalBrand)) {
            return false;
        }
        if (matchPrice && price != finalPrice) {
            return false;
        }
        if (matchQuantity && quantity != finalQuantity) {
            return false;
        }
        if (matchCategory && !category.equals(finalCategory)) {
            return false;
        }
        if (matchDate && date != finalDate) {
            return false;
        }
        return true;
    }

    public int getCode() {
        return code;
    }

    public String getItem() {
        return item;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public int getDate() {
        return date;
    }
}