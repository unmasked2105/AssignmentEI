# 🏗️ Design Patterns Documentation
## Astronaut Daily Schedule Organizer

This document provides detailed tree diagrams and explanations for the three design patterns implemented in the Astronaut Daily Schedule Organizer project.

---

## 📋 Table of Contents
1. [Singleton Pattern](#1-singleton-pattern)
2. [Factory Pattern](#2-factory-pattern)
3. [Observer Pattern](#3-observer-pattern)
4. [Pattern Integration](#4-pattern-integration)

---

## 1. Singleton Pattern

**Purpose**: Ensures only one instance of ScheduleManager exists throughout the application lifecycle.

**File**: `ScheduleManager.java`

### Tree Structure
```
ScheduleManager (Singleton)
├── Static Instance Variable
│   └── private static volatile ScheduleManager instance
├── Private Constructor
│   ├── Map<String, Task> tasks (ConcurrentHashMap)
│   ├── List<TaskObserver> observers (CopyOnWriteArrayList)
│   ├── ScheduleLogger logger
│   └── addObserver(new ConsoleTaskObserver())
├── Public Static Method
│   └── getInstance()
│       ├── Double-checked locking
│       ├── synchronized (ScheduleManager.class)
│       └── Returns singleton instance
└── Instance Methods
    ├── addTask()
    ├── removeTask()
    ├── updateTask()
    ├── getAllTasks()
    ├── getTasksByPriority()
    ├── addObserver()
    ├── removeObserver()
    └── Private notification methods
```

### Implementation Details
```java
public static ScheduleManager getInstance() {
    if (instance == null) {
        synchronized (ScheduleManager.class) {
            if (instance == null) {
                instance = new ScheduleManager();
            }
        }
    }
    return instance;
}
```

### Benefits
- ✅ Single point of control for task management
- ✅ Thread-safe implementation
- ✅ Memory efficient (only one instance)
- ✅ Global access point

---

## 2. Factory Pattern

**Purpose**: Centralizes task creation logic and provides various factory methods for different task types.

**File**: `TaskFactory.java`

### Tree Structure
```
TaskFactory (Static Factory)
├── Private Constructor
│   └── Prevents instantiation
├── Core Factory Method
│   └── createTask(String, String, String, Priority)
│       ├── validateParameters()
│       ├── new Task()
│       └── return Task object
├── Specialized Factory Methods
│   ├── createTask(String, String, String) [Default Priority]
│   ├── createHighPriorityTask(String, String, String)
│   ├── createLowPriorityTask(String, String, String)
│   ├── createTaskFromString(String, String, String, String)
│   ├── createCopy(Task originalTask)
│   ├── createWithModifiedTime(Task, String, String)
│   └── createWithModifiedPriority(Task, Priority)
└── Helper Methods
    ├── validateParameters()
    └── Parameter validation logic
```

### Implementation Examples
```java
// High Priority Task Creation
public static Task createHighPriorityTask(String description, String startTime, String endTime) {
    return createTask(description, startTime, endTime, Priority.HIGH);
}

// Task from String Priority
public static Task createTaskFromString(String description, String startTime, String endTime, String priorityStr) {
    Priority priority = Priority.fromString(priorityStr);
    return createTask(description, startTime, endTime, priority);
}
```

### Benefits
- ✅ Centralized object creation
- ✅ Consistent validation across all task types
- ✅ Easy to extend with new task types
- ✅ Encapsulates complex creation logic

---

## 3. Observer Pattern

**Purpose**: Provides real-time notifications for task-related events and conflicts.

**Files**: 
- `TaskObserver.java` (Interface)
- `ConsoleTaskObserver.java` (Implementation)

### Tree Structure
```
Observer Pattern
├── Subject (ScheduleManager)
│   ├── List<TaskObserver> observers
│   ├── addObserver(TaskObserver)
│   ├── removeObserver(TaskObserver)
│   └── Notification Methods
│       ├── notifyTaskAdded(Task)
│       ├── notifyTaskRemoved(Task)
│       ├── notifyTaskUpdated(Task, Task)
│       ├── notifyTaskConflict(Task, Task)
│       └── notifyTaskCompleted(Task)
├── Observer Interface (TaskObserver)
│   ├── onTaskAdded(Task)
│   ├── onTaskRemoved(Task)
│   ├── onTaskUpdated(Task, Task)
│   ├── onTaskConflict(Task, Task)
│   └── onTaskCompleted(Task)
└── Concrete Observer (ConsoleTaskObserver)
    ├── onTaskAdded() → Console output with ✅
    ├── onTaskRemoved() → Console output with 🗑️
    ├── onTaskUpdated() → Console output with ✏️
    ├── onTaskConflict() → Console output with ⚠️
    └── onTaskCompleted() → Console output with ✅
```

### Interface Definition
```java
public interface TaskObserver {
    void onTaskAdded(Task task);
    void onTaskRemoved(Task task);
    void onTaskUpdated(Task oldTask, Task newTask);
    void onTaskConflict(Task newTask, Task existingTask);
    void onTaskCompleted(Task task);
}
```

### Implementation Example
```java
@Override
public void onTaskConflict(Task newTask, Task existingTask) {
    System.out.println("⚠️ CONFLICT DETECTED:");
    System.out.println("   New task: " + newTask.getDescription() + 
                      " (" + newTask.getStartTime() + " - " + newTask.getEndTime() + ")");
    System.out.println("   Conflicts with: " + existingTask.getDescription() + 
                      " (" + existingTask.getStartTime() + " - " + existingTask.getEndTime() + ")");
}
```

### Benefits
- ✅ Loose coupling between components
- ✅ Real-time event notifications
- ✅ Easy to add new observers
- ✅ Extensible notification system

---

## 4. Pattern Integration

### Overall System Architecture Tree
```
Astronaut Schedule Organizer
├── Entry Point
│   └── App.java
│       └── main() → ScheduleUI.start()
├── User Interface
│   └── ScheduleUI.java
│       ├── Menu System
│       ├── Input Validation
│       └── User Interactions
├── Core Business Logic
│   ├── ScheduleManager (Singleton)
│   │   ├── Task Management
│   │   ├── Conflict Detection
│   │   └── Observer Management
│   └── TaskFactory (Factory Pattern)
│       ├── Task Creation
│       ├── Validation
│       └── Specialized Factories
├── Domain Models
│   ├── Task.java
│   │   ├── Properties (description, times, priority)
│   │   ├── Validation Logic
│   │   └── Business Methods
│   └── Priority.java (Enum)
│       ├── LOW, MEDIUM, HIGH
│       └── Helper Methods
├── Observer System
│   ├── TaskObserver (Interface)
│   └── ConsoleTaskObserver (Implementation)
├── Cross-cutting Concerns
│   ├── ScheduleLogger.java
│   │   ├── File Logging
│   │   ├── Console Logging
│   │   └── Statistics
│   └── Error Handling
└── Testing
    └── ScheduleTest.java
        ├── Unit Tests
        ├── Integration Tests
        └── Demo Scenarios
```

### Pattern Interactions
```
Pattern Flow Diagram
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   ScheduleUI    │───▶│ ScheduleManager │───▶│   TaskFactory   │
│   (Client)      │    │   (Singleton)   │    │   (Factory)     │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         │                       ▼                       │
         │              ┌─────────────────┐              │
         │              │ TaskObserver    │              │
         │              │ (Observer)      │              │
         │              └─────────────────┘              │
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│ User Interface  │    │ Notifications   │    │ Task Objects    │
│ & Validation    │    │ & Logging       │    │ & Validation    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### Design Pattern Benefits Summary

| Pattern | Purpose | Benefits | Implementation |
|---------|---------|----------|----------------|
| **Singleton** | Single instance management | Memory efficiency, Global access | Thread-safe double-checked locking |
| **Factory** | Object creation | Centralized logic, Validation | Static methods with parameter validation |
| **Observer** | Event notifications | Loose coupling, Real-time updates | Interface-based with concrete implementations |

---

## 📁 File Structure Summary

```
src/
├── App.java                 # Entry point
├── ScheduleManager.java     # Singleton Pattern
├── TaskFactory.java         # Factory Pattern
├── TaskObserver.java        # Observer Pattern (Interface)
├── ConsoleTaskObserver.java # Observer Pattern (Implementation)
├── Task.java               # Domain Model
├── Priority.java           # Enumeration
├── ScheduleLogger.java     # Logging & Statistics
├── ScheduleUI.java         # User Interface
└── ScheduleTest.java       # Test Suite
```

---

## 🎯 Key Design Decisions

1. **Singleton for ScheduleManager**: Ensures consistent state management across the application
2. **Factory for Task Creation**: Centralizes validation and provides flexible creation options
3. **Observer for Notifications**: Enables real-time feedback without tight coupling
4. **Thread Safety**: All patterns implemented with thread-safe mechanisms
5. **Extensibility**: Easy to add new observers, task types, and validation rules

This design pattern implementation demonstrates solid software engineering principles and provides a robust, maintainable, and extensible codebase for the Astronaut Daily Schedule Organizer.
