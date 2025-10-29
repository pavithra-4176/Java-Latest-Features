package com.example.java14;

public class InstanceofExample {
    public static void main(String[] args) {
        Object obj = "Hello Java 14";
 
        if (obj instanceof String s) {
            // No need for explicit cast
            System.out.println("String length: " + s.length());
        }
    }
}
