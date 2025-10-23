package com.example.java9;

import java.util.List;

public class StreamExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
 
        System.out.println("TakeWhile < 4:");
        numbers.stream()
               .takeWhile(n -> n < 4)
               .forEach(System.out::println);
 
        System.out.println("DropWhile < 4:");
        numbers.stream()
               .dropWhile(n -> n < 4)
               .forEach(System.out::println);
 
        System.out.println("Iterate with predicate:");
        numbers.stream()
               .limit(5)
               .forEach(System.out::println);
    }
}
