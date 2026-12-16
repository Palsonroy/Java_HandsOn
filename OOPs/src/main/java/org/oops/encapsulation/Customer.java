package org.oops.encapsulation;
//Encapsulation - protects data
/* Notice:
        - Variables are declared private.
        - We access data through public methods.
        - We control how the wallet balance changes.
        - Direct modification from outside is prevented.

 */
public class Customer {
    private String name;
    private double walletbalance;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWalletbalance() {
        return walletbalance;
    }

    public void setWalletbalance(double walletbalance) {
        this.walletbalance = walletbalance;
    }
    public void addMoney(double amount){
        if(amount> 0){
            walletbalance+= amount;
        }
    }
}
