package com.example.java9;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(null);
        System.out.println(name.orElse("Default Name")); // Default if null
 
        Optional<String> otherName = Optional.of("Alice");
        otherName.ifPresent(n -> System.out.println("Name is: " + n));
 
        // Using or() method
        Optional<Object> newName = Optional.ofNullable(null) .or(() -> Optional.of("Fallback Name"));
        System.out.println(newName.get());
    }
}
