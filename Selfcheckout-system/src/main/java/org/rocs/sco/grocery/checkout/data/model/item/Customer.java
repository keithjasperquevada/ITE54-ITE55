package org.rocs.sco.grocery.checkout.data.model.item;

public class Customer {

    private String customerID;
    private String customerName;
    private String address;
    private String contactNumber;

    public Customer(String customerID, String customerName, String address, String contactNumber) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "Customer ID:'" + customerID + '\'' +
                ", Customer: '" + customerName + '\'' +
                ", Adress: '" + address+ '\'' +
                ", Contact Number: '" + contactNumber;
    }
}
