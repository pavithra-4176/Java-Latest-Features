package com.example.java14.java20;


//Define a record
record Point(int x, int y) {}

public class RecordPatternSwitchExample {
 public static void main(String[] args) {
     // Create an object of type Point
     Object obj = new Point(5, 10);

     // Switch expression with record pattern matching
     String type = switch (obj) {
         case Point(int x, int y) -> "Point with x=" + x + " and y=" + y;
         default -> "Unknown";
     };

     // Print the result
     System.out.println(type);
 }
}