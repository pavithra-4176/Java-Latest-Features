package com.example.java14.java19;

//Define a record
record Point(int x, int y) {}

public class RecordPattrenExample {
 public static void main(String[] args) {
     Object obj = new Point(10, 20);
     

     // Pattern matching with record destructuring
     if (obj instanceof Point(int x, int y)) {
         System.out.println("x = " + x + ", y = " + y);
     } else {
         System.out.println("Object is not a Point");
     }
 }
}
