package org.oops.OnlineShoppingApplication;

//OOP concept: Polymorphism

public class UpiPayment implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println(
                "UPI payment successful: Rs. " + amount
        );
    }
}
