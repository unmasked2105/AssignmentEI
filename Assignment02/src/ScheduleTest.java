package com.astronaut.schedule;

public class ScheduleTest {
    
    private ScheduleManager manager;
    
    public ScheduleTest() {
        this.manager = ScheduleManager.getInstance();
        manager.clearAllTasks();
    }
    
    public void runTests() {
        System.out.println("=== TESTING ASTRONAUT SCHEDULE ORGANIZER ===");
        
        testBasicOperations();
        testConflicts();
        testPriorities();
        testCompletion();
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    private void testBasicOperations() {
        System.out.println("\n--- TEST 1: Basic Operations ---");
        
        // Add tasks
        System.out.println("Adding tasks...");
        manager.addTask("Morning Exercise", "07:00", "08:00", Priority.HIGH);
        manager.addTask("Team Meeting", "09:00", "10:00", Priority.MEDIUM);
        manager.addTask("Lunch Break", "12:00", "13:00", Priority.LOW);
        
        // View tasks
        System.out.println("All tasks:");
        for (Task task : manager.getAllTasks()) {
            System.out.println("  " + task.toString());
        }
        
        // Remove task
        System.out.println("\nRemoving 'Morning Exercise'...");
        boolean removed = manager.removeTask("Morning Exercise");
        System.out.println("Removed: " + removed);
        
        System.out.println("Tasks after removal:");
        for (Task task : manager.getAllTasks()) {
            System.out.println("  " + task.toString());
        }
    }
    
    private void testConflicts() {
        System.out.println("\n--- TEST 2: Conflict Detection ---");
        
        manager.clearAllTasks();
        
        // Add task
        manager.addTask("Training", "09:00", "10:00", Priority.HIGH);
        
        // Try conflicting task
        System.out.println("Trying to add conflicting task...");
        boolean conflict = !manager.addTask("Meeting", "09:30", "10:30", Priority.MEDIUM);
        System.out.println("Conflict detected: " + conflict);
        
        // Try non-conflicting task
        System.out.println("Trying to add non-conflicting task...");
        boolean noConflict = manager.addTask("Lunch", "12:00", "13:00", Priority.LOW);
        System.out.println("Task added: " + noConflict);
        
        System.out.println("Current tasks:");
        for (Task task : manager.getAllTasks()) {
            System.out.println("  " + task.toString());
        }
    }
    
    private void testPriorities() {
        System.out.println("\n--- TEST 3: Priority Operations ---");
        
        manager.clearAllTasks();
        
        // Add tasks with different priorities
        manager.addTask("High Task", "08:00", "09:00", Priority.HIGH);
        manager.addTask("Medium Task", "10:00", "11:00", Priority.MEDIUM);
        manager.addTask("Low Task", "12:00", "13:00", Priority.LOW);
        manager.addTask("Another High", "14:00", "15:00", Priority.HIGH);
        
        // View by priority
        System.out.println("High priority tasks:");
        for (Task task : manager.getTasksByPriority(Priority.HIGH)) {
            System.out.println("  " + task.toString());
        }
        
        System.out.println("Medium priority tasks:");
        for (Task task : manager.getTasksByPriority(Priority.MEDIUM)) {
            System.out.println("  " + task.toString());
        }
        
        System.out.println("Low priority tasks:");
        for (Task task : manager.getTasksByPriority(Priority.LOW)) {
            System.out.println("  " + task.toString());
        }
    }
    
    private void testCompletion() {
        System.out.println("\n--- TEST 4: Task Completion ---");
        
        manager.clearAllTasks();
        
        // Add tasks
        manager.addTask("Task 1", "09:00", "10:00", Priority.HIGH);
        manager.addTask("Task 2", "11:00", "12:00", Priority.MEDIUM);
        manager.addTask("Task 3", "13:00", "14:00", Priority.LOW);
        
        // Complete a task
        System.out.println("Completing 'Task 1'...");
        boolean completed = manager.completeTask("Task 1");
        System.out.println("Completed: " + completed);
        
        // View pending and completed
        System.out.println("Pending tasks:");
        for (Task task : manager.getPendingTasks()) {
            System.out.println("  " + task.toString());
        }
        
        System.out.println("Completed tasks:");
        for (Task task : manager.getCompletedTasks()) {
            System.out.println("  " + task.toString());
        }
        
        // Show stats
        System.out.println("\nStatistics:");
        System.out.println("Total: " + manager.getTaskCount());
        System.out.println("Pending: " + manager.getPendingTasks().size());
        System.out.println("Completed: " + manager.getCompletedTasks().size());
    }
    
    public static void main(String[] args) {
        ScheduleTest test = new ScheduleTest();
        test.runTests();
    }
}