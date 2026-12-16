package org.oops.OnlineShoppingApplication;

public class Main {
    public static void main(String[] args) {
        Customer customer =new Customer(101, "Palson");

        Product product =new Product(501, "Laptop", 55000);
        Product product1 =new Product(502, "Mobile", 40000);

        // Select payment method
        PaymentService payment = new UpiPayment();
       PaymentService payment1 = new CardPayment();
        PaymentService payment2 = new NetBankingPayment();
        OrderService orderService = new OrderService(payment2);

        // Place order
        orderService.placeOrder(customer, product1);
    }
}

