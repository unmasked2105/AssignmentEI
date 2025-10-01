package com.astronaut.schedule;

import java.util.List;
import java.util.Scanner;

public class ScheduleUI {
    
    private ScheduleManager manager;
    private Scanner scanner;
    private boolean running;
    
    public ScheduleUI() {
        this.manager = ScheduleManager.getInstance();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }
    
    public void start() {
        System.out.println("=== ASTRONAUT SCHEDULE ORGANIZER ===");
        System.out.println("Welcome! Manage your daily tasks.");
        
        while (running) {
            showMenu();
            handleChoice();
        }
        
        System.out.println("Goodbye!");
        scanner.close();
    }
    
    private void showMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Remove Task");
        System.out.println("4. Edit Task");
        System.out.println("5. Mark Task Complete");
        System.out.println("6. View Tasks by Priority");
        System.out.println("7. View Pending Tasks");
        System.out.println("8. View Completed Tasks");
        System.out.println("9. View Statistics");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }
    
    private void handleChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1: addTask(); break;
                case 2: viewAllTasks(); break;
                case 3: removeTask(); break;
                case 4: editTask(); break;
                case 5: completeTask(); break;
                case 6: viewByPriority(); break;
                case 7: viewPending(); break;
                case 8: viewCompleted(); break;
                case 9: viewStats(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid choice!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void addTask() {
        System.out.println("\n--- ADD TASK ---");
        
        System.out.print("Enter description: ");
        String desc = scanner.nextLine();
        
        System.out.print("Enter start time (HH:mm): ");
        String start = scanner.nextLine();
        
        System.out.print("Enter end time (HH:mm): ");
        String end = scanner.nextLine();
        
        System.out.print("Enter priority (LOW/MEDIUM/HIGH): ");
        String prioStr = scanner.nextLine();
        Priority prio = Priority.fromString(prioStr);
        
        boolean success = manager.addTask(desc, start, end, prio);
        
        if (success) {
            System.out.println("Task added successfully!");
        } else {
            System.out.println("Failed to add task (conflict or error)");
        }
        
        waitForEnter();
    }
    
    private void viewAllTasks() {
        System.out.println("\n--- ALL TASKS ---");
        
        List<Task> tasks = manager.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i).toString());
            }
        }
        
        waitForEnter();
    }
    
    private void removeTask() {
        System.out.println("\n--- REMOVE TASK ---");
        
        List<Task> tasks = manager.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks to remove.");
            waitForEnter();
            return;
        }
        
        System.out.println("Current tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).getDescription());
        }
        
        System.out.print("Enter task description to remove: ");
        String desc = scanner.nextLine();
        
        boolean success = manager.removeTask(desc);
        
        if (success) {
            System.out.println("Task removed!");
        } else {
            System.out.println("Task not found!");
        }
        
        waitForEnter();
    }
    
    private void editTask() {
        System.out.println("\n--- EDIT TASK ---");
        
        List<Task> tasks = manager.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks to edit.");
            waitForEnter();
            return;
        }
        
        System.out.println("Current tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).getDescription());
        }
        
        System.out.print("Enter current task description: ");
        String oldDesc = scanner.nextLine();
        
        System.out.print("Enter new description: ");
        String newDesc = scanner.nextLine();
        
        System.out.print("Enter new start time (HH:mm): ");
        String newStart = scanner.nextLine();
        
        System.out.print("Enter new end time (HH:mm): ");
        String newEnd = scanner.nextLine();
        
        System.out.print("Enter new priority (LOW/MEDIUM/HIGH): ");
        String prioStr = scanner.nextLine();
        Priority newPrio = Priority.fromString(prioStr);
        
        boolean success = manager.updateTask(oldDesc, newDesc, newStart, newEnd, newPrio);
        
        if (success) {
            System.out.println("Task updated!");
        } else {
            System.out.println("Failed to update task!");
        }
        
        waitForEnter();
    }
    
    private void completeTask() {
        System.out.println("\n--- COMPLETE TASK ---");
        
        List<Task> pending = manager.getPendingTasks();
        
        if (pending.isEmpty()) {
            System.out.println("No pending tasks.");
            waitForEnter();
            return;
        }
        
        System.out.println("Pending tasks:");
        for (int i = 0; i < pending.size(); i++) {
            System.out.println((i + 1) + ". " + pending.get(i).getDescription());
        }
        
        System.out.print("Enter task description to complete: ");
        String desc = scanner.nextLine();
        
        boolean success = manager.completeTask(desc);
        
        if (success) {
            System.out.println("Task marked as complete!");
        } else {
            System.out.println("Task not found!");
        }
        
        waitForEnter();
    }
    
    private void viewByPriority() {
        System.out.println("\n--- VIEW BY PRIORITY ---");
        
        System.out.print("Enter priority (LOW/MEDIUM/HIGH): ");
        String prioStr = scanner.nextLine();
        Priority prio = Priority.fromString(prioStr);
        
        List<Task> tasks = manager.getTasksByPriority(prio);
        
        System.out.println("Tasks with " + prio + " priority:");
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i).toString());
            }
        }
        
        waitForEnter();
    }
    
    private void viewPending() {
        System.out.println("\n--- PENDING TASKS ---");
        
        List<Task> pending = manager.getPendingTasks();
        
        if (pending.isEmpty()) {
            System.out.println("No pending tasks.");
        } else {
            for (int i = 0; i < pending.size(); i++) {
                System.out.println((i + 1) + ". " + pending.get(i).toString());
            }
        }
        
        waitForEnter();
    }
    
    private void viewCompleted() {
        System.out.println("\n--- COMPLETED TASKS ---");
        
        List<Task> completed = manager.getCompletedTasks();
        
        if (completed.isEmpty()) {
            System.out.println("No completed tasks.");
        } else {
            for (int i = 0; i < completed.size(); i++) {
                System.out.println((i + 1) + ". " + completed.get(i).toString());
            }
        }
        
        waitForEnter();
    }
    
    private void viewStats() {
        System.out.println("\n--- STATISTICS ---");
        
        System.out.println("Total tasks: " + manager.getTaskCount());
        System.out.println("Pending: " + manager.getPendingTasks().size());
        System.out.println("Completed: " + manager.getCompletedTasks().size());
        
        System.out.println("\nBy Priority:");
        System.out.println("High: " + manager.getTasksByPriority(Priority.HIGH).size());
        System.out.println("Medium: " + manager.getTasksByPriority(Priority.MEDIUM).size());
        System.out.println("Low: " + manager.getTasksByPriority(Priority.LOW).size());
        
        System.out.println("\nOperation Stats:");
        manager.getLogger().printStats();
        
        waitForEnter();
    }
    
    private void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}