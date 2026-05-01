package com.nit.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProducerConsumer {
    public static void main(String[] args) {
        Factory factory = new Factory();

        ExecutorService service = Executors.newFixedThreadPool(2);

        Runnable producer = () -> {                    
            for (int i = 1; i <= 10; i++) {
                factory.produce(i);
            }
        };

        Runnable consumer = () -> {                    
            for (int i = 1; i <= 10; i++) {
                factory.consume();
            }
        };

        service.submit(producer);
        service.submit(consumer);
        service.shutdown();
    }
}

class Factory {
    int sharedBuffer = 0;        
    boolean isEmpty = true;

    public synchronized void produce(int value) {
        while (!isEmpty) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();    
            }
        }
        sharedBuffer = value;
        System.out.println("Produced: " + sharedBuffer);
        isEmpty = false;
        notify();
    }

    public synchronized void consume() {
        while (isEmpty) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();    // ✅ re-sets interrupt flag
            }
        }
        System.out.println("Consumed: " + sharedBuffer);
        isEmpty = true;
        notify();
    }
}