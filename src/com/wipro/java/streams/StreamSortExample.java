package com.wipro.java.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Comparator;
 
public class StreamSortExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 1, 4, 2, 3);
 
        numbers.stream()
               .sorted(Comparator.reverseOrder())
               .forEach(System.out::println);
    }
}
