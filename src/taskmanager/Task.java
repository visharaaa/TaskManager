package taskmanager;

public class Task {
    private int id;
    private String title;
    private String priority; // Can be "Low", "Medium", "High"
    private boolean completed;

    // Constructor
    public Task(int id, String title, String priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false; // Default: Not completed
    }

    // Getter methods
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getPriority() { return priority; }
    public boolean isCompleted() { return completed; }

    // Setter methods
    public void setTitle(String title) { this.title = title; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    // Display task details
    @Override
    public String toString() {
        return "Task ID: " + id + " | " + title + " | Priority: " + priority + " | Completed: " + completed;
    }
}

