package com.example.java14.java20;

import java.util.concurrent.Future;
import java.util.concurrent.StructuredTaskScope;

/*public class StructuredConcurrencyExample {
    public static void main(String[] args) throws Exception {
        // StructuredTaskScope is incubator API in Java 20
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            Future<String> task1 = scope.fork(() -> "Task 1 result");
            Future<String> task2 = scope.fork(() -> "Task 2 result");
            
            scope.join(); // Wait for all tasks
            System.out.println(task1.resultNow()); // Task 1 result
            System.out.println(task2.resultNow()); // Task 2 result
        }
    }
}*/
