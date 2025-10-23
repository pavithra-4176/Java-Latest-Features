package com.example.java9.java11;

public class StringExample {
    public static void main(String[] args) {
        String str = "  Hello Java 11  ";
 
        // strip(): removes leading and trailing whitespaces
        System.out.println(str.strip()); // "Hello Java 11"
 
        // isBlank(): checks if the string is empty or contains only whitespaces
        System.out.println("   ".isBlank()); // true
 
        // lines(): splits string into lines
        String multiLine = "Line1\nLine2\nLine3";
        multiLine.lines().forEach(System.out::println);
 
        // repeat(): repeats the string n times
        System.out.println("Hi! ".repeat(3)); // "Hi! Hi! Hi! "
    }
}
