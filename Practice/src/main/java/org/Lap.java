package org;
@FunctionalInterface
public interface Lap {
    void compile();

    default void show(){
        System.out.println("show method");
    }
    static void display(){
        System.out.println("display method");
    }
}
