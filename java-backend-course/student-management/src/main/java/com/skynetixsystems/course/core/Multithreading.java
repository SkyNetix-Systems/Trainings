package com.skynetixsystems.course.core; /**
 * MULTITHREADING - Java 17
 * Covers: Thread, Runnable, start vs run, sleep, join, synchronization,
 * race conditions, and ExecutorService.
 * Run: javac Multithreading.java && java Multithreading
 */
import java.util.concurrent.*;

public class Multithreading {
    public static void main(String[] args) throws InterruptedException {
        // 1. Extending Thread
        Thread first = new MessageThread();
        first.start();

        // 2. Implementing Runnable
        Thread second = new Thread(() ->
                System.out.println("Runnable task on " + Thread.currentThread().getName()));
        second.start();

        first.join();
        second.join(); // wait for both threads to finish

        // 3. Synchronization protects shared mutable state
        Counter counter = new Counter();
        Runnable incrementTask = () -> {
            for (int i = 0; i < 10_000; i++) counter.increment();
        };
        Thread t1 = new Thread(incrementTask);
        Thread t2 = new Thread(incrementTask);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Synchronized counter: " + counter.getValue());

        // 4. ExecutorService manages a pool of worker threads
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Integer> result = pool.submit(() -> 20 * 2);
            System.out.println("Callable result: " + result.get());
        } catch (ExecutionException ex) {
            System.out.println("Task failed: " + ex.getCause());
        } finally {
            pool.shutdown();
        }

        System.out.println("Main thread completed.");
    }
}

class MessageThread extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(100);
            System.out.println("Thread subclass running on " + getName());
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt(); // restore interrupt status
            System.out.println("Thread was interrupted.");
        }
    }
}

class Counter {
    private int value;

    // synchronized allows one thread at a time to execute this method per object
    synchronized void increment() { value++; }
    synchronized int getValue() { return value; }
}
