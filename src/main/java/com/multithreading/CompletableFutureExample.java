package com.multithreading;

import java.util.concurrent.*;

public class CompletableFutureExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() ->{
            // Simulating a long-running task
            try {
              //  Thread.sleep(2000);
                System.out.println("Task completed! Inside");
            } catch (Exception e) {
                e.printStackTrace();
            }
           // System.out.println("Task completed! Inside");
        });

        System.out.println("Main Task completed!");

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<Integer> f1= executorService.submit(() -> {
            System.out.println("Task 1 completed!");
            return 42; // Returning a value
        });

        f1.get(); // Wait for the task to complete and get the result

        System.out.println("After Main Task completed!");

        executorService.shutdown();
    }
}
