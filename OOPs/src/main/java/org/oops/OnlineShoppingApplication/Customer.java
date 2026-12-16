package org.oops.OnlineShoppingApplication;


public class Customer {
    private int customerId; // encapsulation
    private String customerName;

    public Customer(int id, String name) {
        this.customerId = id;
        this.customerName = name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }
}
