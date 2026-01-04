
package com.isratbd.advjavamid;


public class MainThread {
    public static void main(String[] args) {
        MultiThreading t1 = new MultiThreading();
         MultiThreading t2 = new MultiThreading();
         MultiThreading t3 = new MultiThreading();
        t1.start();
        t2.start();
         t3.start();
        
//        t1.run();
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