package com.wipro.java.streams;

import java.util.Arrays;
import java.util.List;
 
public class StreamMapExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("alice", "bob", "charlie");
 
        names.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);
    }
}
