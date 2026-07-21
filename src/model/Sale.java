package model;

public class Sale {
    private String saleIds;
    private PurchaseItem[]  item;
    private double total;
    private String timestamp;
    public Sale(){}

    public Sale(String saleIds, PurchaseItem[] item, double total, String timestamp) {
        this.saleIds = saleIds;
        this.item = item;
        this.total = total;
        this.timestamp = timestamp;
    }
    public String getSaleIds() {
        return saleIds;
    }
    public void setSaleIds(String saleIds) {
        this.saleIds = saleIds;
    }
    public PurchaseItem[] getItem() {
        return item;
    }
    public void setItem(PurchaseItem[] item) {
        this.item = item;
    }
    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }
    public String getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
