package org.oops.OnlineShoppingApplication;

public class CardPayment implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println(
                "Card payment successful: Rs. " + amount
        );
    }
}
