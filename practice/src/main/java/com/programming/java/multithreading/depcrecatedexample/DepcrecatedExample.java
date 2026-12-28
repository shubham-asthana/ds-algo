package com.programming.java.multithreading.depcrecatedexample;

public class DepcrecatedExample {

    public static void main(String[] args) throws InterruptedException {

        SharedResource sharedResource = new SharedResource();

        System.out.println("Main thread started");

        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1 calling produce method");
            sharedResource.produce();

        });

        Thread thread2 = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 2 calling produce method");
            sharedResource.produce();
        });

        thread1.start();
        thread2.start();

        System.out.println("Main thread waiting for workers");
        thread1.join();
        thread2.join();
        System.out.println("Main thread is finished");
    }
}
