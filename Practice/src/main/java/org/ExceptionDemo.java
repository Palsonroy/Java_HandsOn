package org;

public class ExceptionDemo {
    public static void main(String[] args) {
        try {
        int result=10/0;
        System.out.println("result: "+result);
    } catch (ArithmeticException e) {
            System.out.println("arithmetic exception occurred: "+e.getMessage());
        }
        finally {
            System.out.println("execution completed");
        }
    }
}
