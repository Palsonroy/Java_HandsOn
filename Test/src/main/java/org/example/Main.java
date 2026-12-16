package org.example;

public class Main {
    //instance varibales
    int age;
  static int staticvar=10;
  final int finalvar=20;
//    public Main(){
//        age=25; //initializing instance variable
//    }
     Main(int age){
        this.age=age; //initializing instance variable using parameterized constructor
    }
}


//    void display(String name){
//        System.out.println(name);
    }
    public static void main(String[] args) {
    Main obj = new Main(12);
        System.out.println(obj.age);
        obj.display("John");
        System.out.println(staticvar);


 }
}
