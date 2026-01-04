
package com.isratbd.advjavamid;

// Runnable Interface Implement 
class MultiTask implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try {
                Thread.sleep(500);  
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class MyMultiThreading {
    public static void main(String[] args) {
        
        // Runnable 
        MultiTask task = new MultiTask();

        // Runnable Thread 
        Thread t1 = new Thread(task, "Worker-1");
        Thread t2 = new Thread(task, "Worker-2");
        Thread t3 = new Thread(task, "Worker-3");

        // Thread start
        t1.start();
        t2.start();
        t3.start();

        // Main Thread
        for (int i = 1; i < 5; i++) {
            System.out.println("Main Thread: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
