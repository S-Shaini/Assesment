package model;

public class Dealers {
    private String dealerCode;
    private String company;
    private String phoneNo;
    private String location;
    public Dealers(){}

    public Dealers(String dealerCode, String company, String phoneNo, String location) {
        this.dealerCode = dealerCode;
        this.company = company;
        this.phoneNo = phoneNo;
        this.location = location;
    }
    public String getDealerCode() {
        return dealerCode;
    }
    public void setDealerCode(String dealerCode) {
        this.dealerCode = dealerCode;
    }
    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }
    public String getPhoneNo() {
        return phoneNo;
    }
    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
}
