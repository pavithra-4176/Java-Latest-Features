package com.example.java14;

//Define a record
record Point(int x, int y) {}

public class RecordExample {
 public static void main(String[] args) {
     Point p = new Point(10, 20);

     // Access components
     System.out.println("x = " + p.x() + ", y = " + p.y());

     // toString() is auto-generated
     System.out.println(p); // Output: Point[x=10, y=20]
 }
}