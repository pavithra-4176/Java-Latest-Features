package com.example.java14.java15;

//Sealed parent class
 sealed class Shape permits Circle, Rectangle {}

final class Circle extends Shape {}
final class Rectangle extends Shape {}

public class SealedExample {
 public static void main(String[] args) {
     Shape shape = new Circle();

     if (shape instanceof Circle) {
         System.out.println("This is a Circle");
     } else if (shape instanceof Rectangle) {
         System.out.println("This is a Rectangle");
     }
 }
}