package org.oops.polymorphism;

/*Polymorphism = One name, many behaviours.
- Overloading = Same method name, different parameters.
- Overriding = Child changes parent method implementation.

 */
public class Main {
    public static void main(String[] args) {
        Payment payment; // same parent reference executes  different child impl.
        payment=new UPI();
        payment.pay();

        payment= new NetBanking();
        payment.pay();

        payment= new DebitCard();
        payment.pay();
    }
}
