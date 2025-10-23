package com.example.java9;

interface MyInterface {
    private void log(String message) {
        System.out.println("Logging: " + message);
    }
 
    default void sayHello() {
        log("Hello from default method!");
    }
}
 
class MyClass implements MyInterface {}
 
public class PrivateMethodExample {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.sayHello();  // Uses private method inside interface
    }
}
