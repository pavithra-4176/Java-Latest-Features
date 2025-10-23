package com.example.java9.java12;

public class StringTransformExample {
    public static void main(String[] args) {
        // Original string
        String name = "Alice";
 
        // Using transform() to apply a function and return result
        String upper = name.transform(String::toUpperCase);
        System.out.println("Uppercase: " + upper); // Output: ALICE
 
        // You can also use a lambda expression
        String reversed = name.transform(s -> new StringBuilder(s).reverse().toString());
        System.out.println("Reversed: " + reversed); // Output: ecilA
 
        // Another example: append text
        String greeting = name.transform(s -> "Hello, " + s + "!");
        System.out.println(greeting); // Output: Hello, Alice!
    }
}