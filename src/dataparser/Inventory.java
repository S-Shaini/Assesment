package dataparser;

public class Inventory {
    public String[] splitData(String Data) {
        String[] dataField = Data.split("[|;],", -1);
        return dataField;
    }
}
