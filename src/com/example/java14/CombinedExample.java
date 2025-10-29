package com.example.java14;

record Person(String name, int age) {}

public class CombinedExample {
    public static void main(String[] args) {
        Object obj = new Person("Alice", 25);
 
        if (obj instanceof Person p) {
            String category = switch (p.age()) {
                case 0, 1, 2 -> "Toddler";
                case 3, 4, 5, 6, 7, 8, 9 -> "Child";
                default -> "Adult";
            };
            System.out.println(p.name() + " is an " + category);
        }
    }
}
