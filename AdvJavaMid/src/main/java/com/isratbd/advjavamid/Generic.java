package com.isratbd.advjavamid;
//
//public class Generic {
//// Generic Class
//static class Box<T> {
//private T data;
//
//    public void setData(T data) {
//        this.data = data;
//    }
//
//    public T getData() {
//        return data;
//    }
//
//    public Box(T data) {
//        this.data = data;
//    }
//
//}
//
//public static void main(String[] args){
//Box<Integer> intBox = new Box<>(200);
//Box<String> strBox = new Box<>("It's a string");
//
//    System.out.println("Integer: " + intBox.getData());
//    System.out.println("String: " + strBox.getData());
//    
//}
//}
//}
//}

//

public class Generic{
static class Ball<T>{
private T  value;

        public void setValue(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }

        public Ball(T value) {
            this.value = value;
        }
        
        }

    public static void main(String[] args) {
        Ball<Integer> intBall = new Ball<>(299);
        Ball<String> strBall = new Ball<>("Type changed to string");
        System.out.println("Integer: " + intBall.getValue());
        System.out.println("Sting: " + strBall.getValue());
    }
}