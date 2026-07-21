package model;

public class PurchaseItem {
    private SparePart item;
    private int quantity;

    public PurchaseItem(SparePart item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }
    public SparePart getItem() {
        return item;
    }
    public void setItem(SparePart item) {
        this.item = item;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
