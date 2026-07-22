package model;

public class SparePart {
    private String code;
    private String item;
    private String brand;
    private double price;
    private int quantity;
    private String category;
    private String date;
    private String image;
    public SparePart(){}

        public SparePart(String code, String item, String brand, double price, int quantity, String category, String
        date, String image){
            this.code = code;
            this.item = item;
            this.brand = brand;
            this.price = price;
            this.quantity = quantity;
            this.category = category;
            this.date = date;
            this.image = image;
        }
        public String getCode(){
        return code;
        }
        public void setCode(String code){

        this.code = code;
        }
        public String getItem(){

        return item;
        }
        public void setItem(String item){

        this.item = item;
        }
        public String getBrand(){

        return brand;
        }
        public void setBrand(String brand){

        this.brand = brand;
        }
        public double getPrice(){
        return price;
        }
        public void setPrice(double price){
        this.price = price;
        }
        public int getQuantity(){
        return quantity;
        }
        public void setQuantity(int quantity){
        this.quantity = quantity;
        }
        public String getCategory(){
        return category;
        }
        public void setCategory(String category){
        this.category = category;
        }
        public String getDate() {
        return date;
        }
        public void setDate(String date){
            this.date = date;
        }
        public String getImage(){
            return image;
        }
        public void setImage(String image){
            this.image = image;
        }
        private int lowStockThreshold;
        public int getLowStockThreshold(){
        return lowStockThreshold;
        }
        public void setLowStockThreshold(int lowStockThreshold){
            this.lowStockThreshold = lowStockThreshold;
        }
    }

