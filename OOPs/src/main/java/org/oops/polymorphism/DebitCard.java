package org.oops.polymorphism;

public class DebitCard implements Payment{
    @Override
    public void pay() {
        System.out.println("Processing payment through Debit card");
    }
}
