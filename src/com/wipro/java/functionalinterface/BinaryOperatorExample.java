package com.wipro.java.functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
 
public class BinaryOperatorExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
 
        BinaryOperator<Integer> sum = (a, b) -> a + b;
 
        Integer result = numbers.stream().reduce(0, sum);
        System.out.println("Sum: " + result);
    }
}