package com.example.java9;

import java.util.*;

public class CollectionsExample {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");
        Set<Integer> numbers = Set.of(1, 2, 3);
        Map<String, Integer> ages = Map.of("Alice", 25, "Bob", 30);
 
        System.out.println("List: " + names);
        System.out.println("Set: " + numbers);
        System.out.println("Map: " + ages);
 
        // Immutable: trying to add will throw exception
        // names.add("David"); // UnsupportedOperationException
    }
}