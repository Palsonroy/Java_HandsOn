package org.oops.polymorphism;

public class UPI implements Payment{
    @Override
    public void pay() {
        System.out.println("Processing payment through UPI");
    }
}
