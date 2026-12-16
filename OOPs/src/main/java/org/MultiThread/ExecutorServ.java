package org.MultiThread;

import java.util.concurrent.*;

public class ExecutorServ {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

//        executorService.submit(()->
//            System.out.println("Task 1 executed by: " + Thread.currentThread().getName()));
//
//        executorService.submit(()->
//            System.out.println("Task 2 executed by: " + Thread.currentThread().getName()));
//        executorService.shutdown();

        Callable<Integer> task= () -> 100+200;
        Future<Integer> future = executorService.submit(task);
        System.out.println(future.get());
        executorService.shutdown();

    }
}
