package org.example;

public class Marks {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("Hello World! " + i);
        }
        int i=1;
        while(i<=5){
            System.out.println(" from while Hello World! " + i);
            i++;
        }

        int k=6;
        do{
            System.out.println(" from do while Hello World! " + k);
            k++;
        }while(k<=5);




        int marks = 40;

        if (marks >= 90) {

            System.out.println("Grade: A");
        } else if (marks >= 80) {
            System.out.println("Grade: B");
        } else if (marks >= 70) {
            System.out.println("Grade: C");
        } else if (marks >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        String name="Java"; //literal way of creating string, scp
        String firstName= new String("Java"); //using new keyword stroed in heap memory
        System.out.println(name==firstName); //false, compares memory location
        System.out.println(name.equals(firstName)); //true, compares value
    }
}
