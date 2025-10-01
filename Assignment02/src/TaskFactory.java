package com.astronaut.schedule;

public class TaskFactory {
    
    public static Task createTask(String desc, String start, String end, Priority prio) {
        return new Task(desc, start, end, prio);
    }

    public static Task createTask(String desc, String start, String end) {
        return new Task(desc, start, end, Priority.MEDIUM);
    }

    public static Task createHighTask(String desc, String start, String end) {
        return new Task(desc, start, end, Priority.HIGH);
    }

    public static Task createLowTask(String desc, String start, String end) {
        return new Task(desc, start, end, Priority.LOW);
    }
}
