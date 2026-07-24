package service;
import model.SparePart;

public class InventoryService {
    public SparePart[] getLowStockItems(SparePart[] allItems) {
        SparePart[] tempArray = new SparePart[allItems.length];
        int count = 0;
        for (int i = 0; i < allItems.length; i++) {
            if (allItems[i].getQuantity() < allItems[i].getLowStockThreshold()) {
                tempArray[count] = allItems[i];
                count++;
            }
        }
        SparePart[] result = new SparePart[count];
        for (int i = 0; i < count; i++) {
            result[i] = tempArray[i];
        }
        return result;
    }
    public boolean isDuplicateCode(SparePart[] allItems, String code) {
        for (int i = 0; i < allItems.length; i++) {
            if (allItems[i].getCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }

    public SparePart[] searchItems(SparePart[] allItems, String category, double minPrice, double maxPrice, String keyword) {
        SparePart[] tempArray = new SparePart[allItems.length];
        int count = 0;

        for (int i = 0; i < allItems.length; i++) {
            SparePart part = allItems[i];
            boolean matches = true;
            if (!category.equals("") && !part.getCategory().equalsIgnoreCase(category)) {
                matches = false;
            }
            if (part.getPrice() < minPrice || part.getPrice() > maxPrice) {
                matches = false;
            }
            if (!keyword.equals("") && !part.getItem().toLowerCase().contains(keyword.toLowerCase())) {
                matches = false;
            }
            if (matches) {
                tempArray[count] = part;
                count++;
            }
        }
        SparePart[] result = new SparePart[count];
        for (int i = 0; i < count; i++) {
            result[i] = tempArray[i];
        }
        return result;
    }

    public String stockStatus(SparePart item) {
        if (item.getQuantity() < 0 || item.getLowStockThreshold() < 0) {
            return "Invalid data";
        } else if (item.getQuantity() < item.getLowStockThreshold()) {
            return "Low stock";
        } else {
            return "In stock";
        }
    }

    public SparePart[] sortItems(SparePart[] allItems) {
        SparePart[] sorted = new SparePart[allItems.length];
        for (int i = 0; i < allItems.length; i++) {
            sorted[i] = allItems[i];
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1; j++) {
                if (sorted[j].getCategory().compareTo(sorted[j + 1].getCategory()) > 0) {
                    SparePart temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                } else if (sorted[j].getCategory().equals(sorted[j + 1].getCategory()) && sorted[j].getCode().compareTo(sorted[j + 1].getCode()) > 0) {
                    SparePart temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        return sorted;
    }
}
