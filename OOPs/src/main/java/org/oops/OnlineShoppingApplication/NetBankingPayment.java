package org.oops.OnlineShoppingApplication;

public class NetBankingPayment implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println(
                "NetBanking payment successful: Rs. " + amount
        );
    }
}
