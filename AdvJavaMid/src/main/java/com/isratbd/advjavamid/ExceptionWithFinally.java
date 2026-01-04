package com.isratbd.advjavamid;

public class ExceptionWithFinally {

    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception found: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
