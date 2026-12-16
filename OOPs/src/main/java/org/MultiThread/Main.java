package org.MultiThread;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        MyThread myThread = new MyThread();
        myThread.start();

        Thread thread = new Thread(new MyRunnableThread());
        thread.start();


        OrderService orderService = new OrderService();

        Thread t1= new Thread(()->{
            for (int i=0; i<10000; i++){
                orderService.incrementCount();
            }
        });
        Thread t2= new Thread(()->{
            for (int i=0; i<10000; i++){
                orderService.incrementCount();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(orderService.count);
    }
}
