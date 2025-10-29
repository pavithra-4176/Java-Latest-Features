package com.example.java14.java19;

public class PatternMatchingSwitchExample {
    public static void main(String[] args) {
        Object obj = 42; // Can also try "Hello" or 3.14
 
        // Switch expression with pattern matching
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s  -> "String: " + s;
            default        -> "Unknown type";
        };
 
        System.out.println(result);
    }
}
 
