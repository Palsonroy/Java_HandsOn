package org.oops.OnlineShoppingApplication;

public class Product {
    private int productId;
    private String productName;
    private double price;

// using constructor to initialize product details

    public Product(int id, String name, double price) {
        this.productId = id;
        this.productName = name;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}
