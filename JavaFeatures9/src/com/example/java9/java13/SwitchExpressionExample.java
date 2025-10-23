package com.example.java9.java13;

public class SwitchExpressionExample {
    public static void main(String[] args) {
        int day = 5;
 
        // Using switch expression with multiple labels
        String type = switch(day) {
            case 6, 7 -> "Weekend";   // Saturday or Sunday
            default -> "Weekday";     // Monday to Friday
        };
 
        System.out.println("Day " + day + " is a " + type);
    }
}
