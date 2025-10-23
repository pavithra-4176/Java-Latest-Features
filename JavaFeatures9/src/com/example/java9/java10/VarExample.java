package com.example.java9.java10;

import java.util.ArrayList;
import java.util.List;
 
public class VarExample {
    public static void main(String[] args) {
        var name = "Alice";  // Compiler infers String
        var age = 25;        // Compiler infers int
        var numbers = new ArrayList<Integer>(); // Compiler infers ArrayList<Integer>
 
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
 
        numbers.add(10);
        numbers.add(20);
        System.out.println("Numbers: " + numbers);
    }
}