package org.oops.polymorphism;

public class NetBanking implements Payment {
    @Override
    public void pay() {
        System.out.println("Processing payment through netBanking");
    }
}
