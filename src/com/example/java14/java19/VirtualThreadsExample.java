package com.example.java14.java19;

public class VirtualThreadsExample {
    public static void main(String[] args) throws InterruptedException {
        Thread vt = Thread.ofVirtual().start(() ->
            System.out.println("Hello from a Virtual Thread!")
        );
 
        vt.join(); // Wait for virtual thread to finish
    }
}
