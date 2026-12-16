package org.oops.encapsulation;


public class Main {
    public static void main(String[] args) {
       Customer customer= new Customer();
       customer.setName("palson");
       customer.setWalletbalance(500);
       customer.addMoney(5000);
        System.out.println(customer.getName());
        System.out.println(customer.getWalletbalance());

    }
}