import java.time.LocalDate;
// Simple data class representing a study task.
public class Task {
    // Unique ID for the task (could be a UUID or a simple counter in a real app)
    private final String id;
    private final String title;
    private final String course;
    private final int estimatedMinutes;
    private final int priority; // 1 (low) to 5 (high)
    private final LocalDate dueDate;
    private boolean completed;
// Constructor to initialize a Task object with all necessary fields.
    public Task(String id, String title, String course, int estimatedMinutes, int priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.course = course;
        this.estimatedMinutes = estimatedMinutes;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = false;
    }
// Getters for all fields, and a method to mark the task as completed.
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCourse() { return course; }
    public int getEstimatedMinutes() { return estimatedMinutes; }
    public int getPriority() { return priority; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() { this.completed = true; }
// Override toString for easy display of task information.
    @Override
    public String toString() {
        return String.format("[%s] %s | %s | %d min | P%d | Due: %s | %s",
                id, title, course, estimatedMinutes, priority, dueDate, completed ? "DONE" : "TODO");
    }
}
// This class represents a study task with attributes like title, course, estimated time, priority, and due date. It also has a unique ID and a completion status.