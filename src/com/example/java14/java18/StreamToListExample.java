package com.example.java14.java18;

import java.util.List;
import java.util.stream.Stream;
 
public class StreamToListExample {
    public static void main(String[] args) {
        List<String> list = Stream.of("Apple", "Banana", "Cherry")
                                  .toList();
        System.out.println(list); // [Apple, Banana, Cherry]
    }
}
