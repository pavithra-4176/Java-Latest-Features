package com.wipro.java.functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
 
public class FunctionExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
 
        Function<String, Integer> stringLength = s -> s.length();
 
        names.stream()
             .map(stringLength)
             .forEach(System.out::println);
    }
}
