package org;

 class Account {
    private double balance;

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("deposited: "+amount);
        }else{
            System.out.println("invalid amount");
        }

    }
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.println("withdrawn: "+amount);
        }else{
            System.out.println("invalid amount");
        }
    }
    public double getBalance() {
        return balance;
    }
    }

    public class Main{
        public static void main(String[] args) {
           Account acc=new Account();
           acc.deposit(500);
           acc.withdraw(200);
            System.out.println("final balance: "+acc.getBalance());

        }
    }

