package com.wipro.java.streams;

import java.util.*;
import java.util.stream.Collectors;
 
public class StreamCollectExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie");
 
        List<String> result = names.stream()
                                   .filter(name -> name.startsWith("A"))
                                   .collect(Collectors.toList());
 
        System.out.println(result);
    }
}
