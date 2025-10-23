package com.wipro.java.streams;

import java.util.Arrays;
import java.util.List;
 
public class StreamCountExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25);
 
        long count = numbers.stream()
                            .filter(n -> n > 10)
                            .count();
 
        System.out.println("Count: " + count);
    }
}