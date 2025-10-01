package com.astronaut.schedule;

import java.util.HashMap;
import java.util.Map;

public class ScheduleLogger {
    
    private static ScheduleLogger instance;
    private Map<String, Integer> counts = new HashMap<>();
    
    private ScheduleLogger() {
        System.out.println("Logger started");
    }
    
    public static ScheduleLogger getInstance() {
        if (instance == null) {
            instance = new ScheduleLogger();
        }
        return instance;
    }
    
    public void logInfo(String msg) {
        System.out.println("INFO: " + msg);
        count("INFO");
    }
    
    public void logError(String msg) {
        System.out.println("ERROR: " + msg);
        count("ERROR");
    }
    
    public void logTask(String op, String task) {
        System.out.println("TASK: " + op + " " + task);
        count(op);
    }
    
    private void count(String op) {
        counts.put(op, counts.getOrDefault(op, 0) + 1);
    }
    
    public void printStats() {
        System.out.println("Stats:");
        for (String key : counts.keySet()) {
            System.out.println(key + ": " + counts.get(key));
        }
    }
}
