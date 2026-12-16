package org.oops.OnlineShoppingApplication;

//OOP concepts: Abstraction, Polymorphism and Dependency Inversion

public class OrderService {

/* We are depending on an interface rather than directly creating UpiPayment or CardPayment.
This is Dependency Inversion Principle.

 */
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(Customer customer, Product product) {

        System.out.println("Order placed successfully!");

        System.out.println(
                "Customer: " + customer.getCustomerName()
        );

        System.out.println(
                "Product: " + product.getProductName()
        );

        System.out.println(
                "Amount: Rs. " + product.getPrice()
        );

        paymentService.processPayment(product.getPrice());

        System.out.println("Order completed!");
    }
}
