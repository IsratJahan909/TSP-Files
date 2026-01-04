
package com.abc.advancemid;


// Generic Box Class
class Box<T> {
    private T item;
    

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

// Main Class
public class Generic {
    public static void main(String[] args) {
        // Mango Box
        Box<String> mangoBox = new Box<>();
        mangoBox.setItem("Am");
        System.out.println("Mango Box e ache: " + mangoBox.getItem());

        // Orange Box
        Box<Integer> orangeBox = new Box<>();
        orangeBox.setItem(10); 
        System.out.println("Orange Box e ache: " + orangeBox.getItem());
    }
}