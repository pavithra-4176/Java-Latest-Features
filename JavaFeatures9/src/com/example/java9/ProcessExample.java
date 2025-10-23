package com.example.java9;

public class ProcessExample {
    public static void main(String[] args) {
        ProcessHandle current = ProcessHandle.current();
        System.out.println("Current PID: " + current.pid());
 
        current.info().command().ifPresent(cmd -> System.out.println("Command: " + cmd));
        current.info().startInstant().ifPresent(start -> System.out.println("Start Time: " + start));
    }
}
