package com.astronaut.schedule;

public class ConsoleTaskObserver implements TaskObserver {
    
    @Override
    public void onTaskAdded(Task task) {
        System.out.println("Task added: " + task.getDescription());
    }
    
    @Override
    public void onTaskRemoved(Task task) {
        System.out.println("Task removed: " + task.getDescription());
    }
    
    @Override
    public void onTaskUpdated(Task oldTask, Task newTask) {
        System.out.println("Task updated from " + oldTask.getDescription() + " to " + newTask.getDescription());
    }
    
    @Override
    public void onTaskConflict(Task newTask, Task existingTask) {
        System.out.println("CONFLICT! " + newTask.getDescription() + " conflicts with " + existingTask.getDescription());
    }
    
    @Override
    public void onTaskCompleted(Task task) {
        System.out.println("Task completed: " + task.getDescription());
    }
}
