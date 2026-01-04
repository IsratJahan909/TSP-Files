package com.isratbd.advjavamid;

public class MultiThreading extends Thread {

    @Override
    public void run() {
        for (int i = 1; i < 5; i++) {
            System.out.println("Thread-1: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }




}
