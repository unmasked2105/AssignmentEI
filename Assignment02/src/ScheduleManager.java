package com.astronaut.schedule;

import java.util.*;

public class ScheduleManager {
    
    private static ScheduleManager instance;
    private Map<String, Task> tasks;
    private List<TaskObserver> observers;
    private ScheduleLogger logger;
    
    private ScheduleManager() {
        this.tasks = new HashMap<>();
        this.observers = new ArrayList<>();
        this.logger = ScheduleLogger.getInstance();
        addObserver(new ConsoleTaskObserver());
        logger.logInfo("ScheduleManager started");
    }
    
    public static ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }
    
    public boolean addTask(String desc, String start, String end, Priority prio) {
        try {
            logger.logInfo("Adding task: " + desc);
            
            Task newTask = TaskFactory.createTask(desc, start, end, prio);
            
            // Check for conflicts
            Task conflict = findConflict(newTask);
            if (conflict != null) {
                logger.logError("Conflict found");
                notifyConflict(newTask, conflict);
                return false;
            }
            
            tasks.put(newTask.getId(), newTask);
            logger.logTask("ADD", newTask.getDescription());
            notifyAdded(newTask);
            return true;
            
        } catch (Exception e) {
            logger.logError("Failed to add task: " + e.getMessage());
            return false;
        }
    }
    
    public boolean addTask(String desc, String start, String end) {
        return addTask(desc, start, end, Priority.MEDIUM);
    }
    
    public boolean removeTask(String desc) {
        try {
            logger.logInfo("Removing task: " + desc);
            
            Task toRemove = null;
            for (Task task : tasks.values()) {
                if (task.getDescription().equalsIgnoreCase(desc)) {
                    toRemove = task;
                    break;
                }
            }
            
            if (toRemove != null) {
                tasks.remove(toRemove.getId());
                logger.logTask("REMOVE", toRemove.getDescription());
                notifyRemoved(toRemove);
                return true;
            } else {
                logger.logError("Task not found");
                return false;
            }
            
        } catch (Exception e) {
            logger.logError("Failed to remove task: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updateTask(String oldDesc, String newDesc, String newStart, String newEnd, Priority newPrio) {
        try {
            Task oldTask = null;
            for (Task task : tasks.values()) {
                if (task.getDescription().equalsIgnoreCase(oldDesc)) {
                    oldTask = task;
                    break;
                }
            }
            
            if (oldTask == null) {
                logger.logError("Task not found for update");
                return false;
            }
            
            Task newTask = TaskFactory.createTask(newDesc, newStart, newEnd, newPrio);
            
            // Check conflicts (excluding the task being updated)
            Task conflict = null;
            for (Task task : tasks.values()) {
                if (!task.getId().equals(oldTask.getId()) && task.overlapsWith(newTask)) {
                    conflict = task;
                    break;
                }
            }
            
            if (conflict != null) {
                notifyConflict(newTask, conflict);
                return false;
            }
            
            tasks.remove(oldTask.getId());
            tasks.put(newTask.getId(), newTask);
            logger.logTask("UPDATE", newTask.getDescription());
            notifyUpdated(oldTask, newTask);
            return true;
            
        } catch (Exception e) {
            logger.logError("Failed to update task: " + e.getMessage());
            return false;
        }
    }
    
    public boolean completeTask(String desc) {
        try {
            for (Task task : tasks.values()) {
                if (task.getDescription().equalsIgnoreCase(desc)) {
                    task.markCompleted();
                    logger.logTask("COMPLETE", task.getDescription());
                    notifyCompleted(task);
                    return true;
                }
            }
            logger.logError("Task not found for completion");
            return false;
        } catch (Exception e) {
            logger.logError("Failed to complete task: " + e.getMessage());
            return false;
        }
    }
    
    public List<Task> getAllTasks() {
        List<Task> result = new ArrayList<>(tasks.values());
        result.sort((t1, t2) -> t1.getStartTime().compareTo(t2.getStartTime()));
        return result;
    }
    
    public List<Task> getTasksByPriority(Priority prio) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.getPriority() == prio) {
                result.add(task);
            }
        }
        result.sort((t1, t2) -> t1.getStartTime().compareTo(t2.getStartTime()));
        return result;
    }
    
    public List<Task> getPendingTasks() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (!task.isCompleted()) {
                result.add(task);
            }
        }
        result.sort((t1, t2) -> t1.getStartTime().compareTo(t2.getStartTime()));
        return result;
    }
    
    public List<Task> getCompletedTasks() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (task.isCompleted()) {
                result.add(task);
            }
        }
        result.sort((t1, t2) -> t1.getStartTime().compareTo(t2.getStartTime()));
        return result;
    }
    
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
    
    public int getTaskCount() {
        return tasks.size();
    }
    
    public void clearAllTasks() {
        tasks.clear();
        logger.logInfo("All tasks cleared");
    }
    
    private Task findConflict(Task newTask) {
        for (Task task : tasks.values()) {
            if (task.overlapsWith(newTask)) {
                return task;
            }
        }
        return null;
    }
    
    public void addObserver(TaskObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
            logger.logInfo("Observer added");
        }
    }
    
    public void removeObserver(TaskObserver observer) {
        if (observers.remove(observer)) {
            logger.logInfo("Observer removed");
        }
    }
    
    private void notifyAdded(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskAdded(task);
        }
    }
    
    private void notifyRemoved(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskRemoved(task);
        }
    }
    
    private void notifyUpdated(Task oldTask, Task newTask) {
        for (TaskObserver observer : observers) {
            observer.onTaskUpdated(oldTask, newTask);
        }
    }
    
    private void notifyConflict(Task newTask, Task existingTask) {
        for (TaskObserver observer : observers) {
            observer.onTaskConflict(newTask, existingTask);
        }
    }
    
    private void notifyCompleted(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskCompleted(task);
        }
    }
    
    public ScheduleLogger getLogger() {
        return logger;
    }
}