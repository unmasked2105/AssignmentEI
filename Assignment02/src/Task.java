package com.astronaut.schedule;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private String desc;
    private LocalTime start;
    private LocalTime end;
    private Priority prio;
    private boolean done;
    private String id;

    private static final DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");

    public Task(String description, String startTime, String endTime, Priority priority) {
        this.desc = description;
        this.start = LocalTime.parse(startTime, timeFormat);
        this.end = LocalTime.parse(endTime, timeFormat);
        this.prio = priority;
        this.done = false;
        this.id = "task_" + System.currentTimeMillis();
    }

    public boolean overlapsWith(Task other) {
        if (other == null) return false;
        return (this.start.isBefore(other.end) && this.end.isAfter(other.start));
    }

    public void markCompleted() {
        this.done = true;
    }

    public String getDescription() { return desc; }
    public LocalTime getStartTime() { return start; }
    public LocalTime getEndTime() { return end; }
    public Priority getPriority() { return prio; }
    public boolean isCompleted() { return done; }
    public String getId() { return id; }

    @Override
    public String toString() {
        String status = done ? "[DONE] " : "";
        return status + start.format(timeFormat) + " - " + end.format(timeFormat) + 
               ": " + desc + " [" + prio.name() + "]";
    }
}
