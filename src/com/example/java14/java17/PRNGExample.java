package com.example.java14.java17;

import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
 
public class PRNGExample {
    public static void main(String[] args) {
        RandomGenerator rng = RandomGeneratorFactory.of("L32X64MixRandom").create();
        System.out.println(rng.nextInt(100)); // Random number 0-99
    }
}