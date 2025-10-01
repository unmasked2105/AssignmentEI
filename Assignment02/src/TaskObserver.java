package com.astronaut.schedule;

public interface TaskObserver {
    void onTaskAdded(Task task);
    void onTaskRemoved(Task task);
    void onTaskUpdated(Task oldTask, Task newTask);
    void onTaskConflict(Task newTask, Task existingTask);
    void onTaskCompleted(Task task);
}
