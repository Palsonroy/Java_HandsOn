package org.MultiThread;

public class OrderService {

    int count=0;

    synchronized void incrementCount(){
        count++;
    }
}
