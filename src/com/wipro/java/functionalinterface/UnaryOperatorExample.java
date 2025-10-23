package com.wipro.java.functionalinterface;
import java.util.Arrays;
import java.util.List;
import java.util.function.UnaryOperator;
 
public class UnaryOperatorExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
 
        UnaryOperator<Integer> square = n -> n * n;
 
        numbers.stream()
               .map(square)
               .forEach(System.out::println);
    }
}
 
