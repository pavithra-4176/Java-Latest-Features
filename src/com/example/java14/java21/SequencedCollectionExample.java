package com.example.java14.java21;

import java.util.LinkedList;
import java.util.SequencedCollection;
 
public class SequencedCollectionExample {
    public static void main(String[] args) {
        SequencedCollection<String> names = new LinkedList<>();
        names.add("Alice");
        names.add("Bob");
        names.addFirst("Charlie"); // Insert at beginning
 
        System.out.println(names); // [Charlie, Alice, Bob]
    }
}
