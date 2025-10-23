package com.wipro.java;

interface Vehicle {
    void start();
    
    default void honk() {
        System.out.println("Vehicle is honking!");
    }
}
 
class Car implements Vehicle {
    public void start() {
        System.out.println("Car started");
    }
}
 
public class DefaultMethodExample {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.honk();  // Calls default method
    }
}
