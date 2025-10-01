# 🚀 Astronaut Daily Schedule Organizer

A comprehensive Java console application that helps astronauts organize their daily schedules with advanced features including task management, conflict detection, and priority handling.

## 📋 Features

### Core Functionality
- ✅ **Add Tasks**: Create new tasks with description, start time, end time, and priority
- ✅ **Remove Tasks**: Delete existing tasks from the schedule
- ✅ **View Tasks**: Display all tasks sorted by start time
- ✅ **Conflict Detection**: Automatically detect and prevent overlapping tasks
- ✅ **Error Handling**: Comprehensive validation and error messages

### Optional Features
- ✅ **Edit Tasks**: Modify existing task details
- ✅ **Task Completion**: Mark tasks as completed
- ✅ **Priority Filtering**: View tasks by priority level (HIGH, MEDIUM, LOW)
- ✅ **Statistics**: Track application usage and task statistics
- ✅ **Logging**: Detailed logging of all operations

## 🏗️ Design Patterns Implemented

### 1. Singleton Pattern
- **ScheduleManager**: Ensures only one instance manages all tasks
- Thread-safe implementation with double-checked locking

### 2. Factory Pattern
- **TaskFactory**: Centralized task creation with various factory methods
- Supports different priority levels and validation

### 3. Observer Pattern
- **TaskObserver**: Interface for receiving task event notifications
- **ConsoleTaskObserver**: Console-based notification implementation
- Real-time conflict and operation notifications

## 📁 Project Structure

```
src/
├── App.java                 # Main application entry point
├── Task.java               # Task entity with validation
├── Priority.java           # Priority enumeration
├── TaskFactory.java        # Factory for creating tasks
├── ScheduleManager.java    # Singleton task manager
├── TaskObserver.java       # Observer interface
├── ConsoleTaskObserver.java # Console notification implementation
├── ScheduleLogger.java     # Logging mechanism
├── ScheduleUI.java         # Console user interface
└── ScheduleTest.java       # Comprehensive test suite
```

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- Command line terminal

### Compilation
```bash
# Navigate to src directory
cd src

# Compile all Java files
javac -d ../lib *.java
```

### Running the Application
```bash
# Navigate to lib directory
cd lib

# Run the main application
java com.astronaut.schedule.App

# Or run the test suite
java com.astronaut.schedule.ScheduleTest
```

## 💡 Usage Examples

### Adding Tasks
```
Input: Add Task("Morning Exercise", "07:00", "08:00", "High")
Output: ✅ Task added successfully: Morning Exercise
        Time: 07:00 - 08:00
        Priority: HIGH
```

### Conflict Detection
```
Input: Add Task("Training Session", "09:30", "10:30", "High")
Output: ⚠️ CONFLICT DETECTED:
        New task: Training Session (09:30 - 10:30)
        Conflicts with: Team Meeting (09:00 - 10:00)
        Please choose a different time slot.
```

### Viewing Tasks
```
Output:
1. 07:00 - 08:00: Morning Exercise [High]
2. 09:00 - 10:00: Team Meeting [Medium]
3. 12:00 - 13:00: Lunch Break [Low]
```

## 🔧 Key Classes and Methods

### Task Class
- `overlapsWith(Task other)`: Checks for time conflicts
- `markCompleted()`: Marks task as completed
- `getDetailedInfo()`: Returns formatted task information

### ScheduleManager Class
- `addTask()`: Adds new task with conflict detection
- `removeTask()`: Removes task by description
- `updateTask()`: Updates existing task
- `getTasksByPriority()`: Filters tasks by priority
- `getPendingTasks()`: Returns incomplete tasks

### TaskFactory Class
- `createTask()`: Main factory method
- `createHighPriorityTask()`: Creates high-priority tasks
- `createLowPriorityTask()`: Creates low-priority tasks
- `createCopy()`: Creates task copies

## 📊 Error Handling

The application handles various error scenarios:

1. **Invalid Time Format**: `"Invalid time format. Expected HH:mm format (e.g., 09:30)"`
2. **Task Conflicts**: `"Task conflicts with existing task"`
3. **Empty Descriptions**: `"Task description cannot be null or empty"`
4. **Invalid Priority**: `"Invalid priority. Valid priorities are: LOW, MEDIUM, HIGH"`
5. **Task Not Found**: `"Task not found"`

## 📈 Logging and Statistics

- **File Logging**: All operations logged to `schedule_app.log`
- **Console Logging**: Real-time operation feedback
- **Statistics Tracking**: Count of all operations performed
- **Performance Monitoring**: Track application usage patterns

## 🧪 Testing

The application includes a comprehensive test suite (`ScheduleTest.java`) that demonstrates:

- Basic CRUD operations
- Conflict detection
- Input validation
- Priority operations
- Task completion
- Task editing
- Statistics and logging

## 🎯 SOLID Principles

- **Single Responsibility**: Each class has a single, well-defined purpose
- **Open/Closed**: Extensible through observer pattern
- **Liskov Substitution**: Observer implementations are interchangeable
- **Interface Segregation**: Clean, focused interfaces
- **Dependency Inversion**: High-level modules depend on abstractions

## 🔒 Thread Safety

- **ConcurrentHashMap**: Thread-safe task storage
- **CopyOnWriteArrayList**: Thread-safe observer management
- **Synchronized Methods**: Thread-safe singleton implementation
- **Immutable Objects**: Task objects are immutable after creation

## 📝 Future Enhancements

- Database persistence
- Web-based interface
- Task categories and tags
- Recurring tasks
- Task dependencies
- Export/import functionality
- Mobile app integration

## 👨‍💻 Development

This project demonstrates:
- Object-oriented programming principles
- Design pattern implementation
- Error handling and validation
- User interface design
- Testing methodologies
- Code documentation
- Performance optimization

## 📄 License

This project is created for educational purposes as part of an assignment demonstrating Java programming skills and design patterns.