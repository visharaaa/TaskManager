package taskmanager;

import java.util.Scanner;

public class TaskList {
    private TaskNode head; // Head of the list - very first task
    private TaskStack undoStack = new TaskStack(); // Stack for undo
    private Task lastAddedTask; // Store the last added task
    private volatile boolean stopProcessing = false;


    public TaskList() {
        this.head = null; // Initially the list is empty
    }

    // Method to add task
    public void addTask(Task task) {
        // Validate task ID
        if (task.getId() < 1 || task.getId() > 999) {
            System.out.println("Error: Task ID must be between 001 and 999.");
            return;
        }

        // Ensure Task ID is unique
        if (isTaskIdExists(task.getId())) {
            System.out.println("Error: Task ID already exists!");
            return;
        }

        TaskNode newNode = new TaskNode(task);
        lastAddedTask = task;

        // If the list is empty or the new task has High priority, add it at the front of the list
        if (head == null || task.getPriority().equalsIgnoreCase("High")) {
            newNode.next = head;
            head = newNode;
            return;
        }

        TaskNode current = head;
        while (current.next != null && !current.next.task.getPriority().equalsIgnoreCase("Low")) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    public boolean isTaskIdExists(int taskId) {
        TaskNode current = head;
        while (current != null) {
            if (current.task.getId() == taskId) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Method to display all tasks
    public void displayTasks() {
        TaskNode current = head;
        if (current == null) {
            System.out.println("No tasks available.");
            return;
        }
        while (current != null) {
            System.out.println(current.task); // Print task
            current = current.next; // Move to the next node
        }
    }

    // Method to remove a task by ID
    public void removeTask(int taskId) {
        if (head == null) {
            System.out.println("Task list is empty.");
            return;
        }


        if (head.task.getId() == taskId) {
            undoStack.push(head.task); // Save task for undo
            head = head.next;
            System.out.println("Task ID " + taskId + " removed.");
            return;
        }

        TaskNode current = head;
        while (current.next != null && current.next.task.getId() != taskId) {
            current = current.next;
        }

        if (current.next != null) {
            undoStack.push(current.next.task); // Save task for undo
            current.next = current.next.next;
            System.out.println("Task ID " + taskId + " removed.");
        } else {
            System.out.println("Task ID " + taskId + " not found.");
        }
    }

    // Method to undo last removed task
    public void undoLastAction() {
        Task undoneTask = undoStack.pop();
        if (undoneTask != null) {
            addTask(undoneTask);
            System.out.println("Undo successful: Task ID " + undoneTask.getId() + " restored.");
        } else {
            System.out.println("No tasks to be undone.");
        }
    }

    // Method to search for a task by its ID
    public Task searchTask(int taskId) {
        TaskNode current = head;
        while (current != null) {
            if (current.task.getId() == taskId) {
                return current.task;
            }
            current = current.next;
        }
        return null;
    }

    // Method to search tasks by a keyword in the title
    public void searchTaskByKeyword(String keyword) {
        TaskNode current = head;
        boolean found = false;

        while (current != null) {
            if (current.task.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(current.task);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("No tasks found matching the keyword: " + keyword);
        }
    }

    //Method to manually mark task as completed
    public void markTaskCompleted(int taskId) {
        TaskNode current = head;
        while (current != null) {
            if (current.task.getId() == taskId) {
                // Check if specified task is already completed
                if (current.task.isCompleted()) {
                    System.out.println("Task ID " + taskId + " is already marked as completed.");
                    return;
                }
                current.task.setCompleted(true);
                System.out.println("Task ID " + taskId + " marked as completed.");
                return;
            }
            current = current.next;
        }
        System.out.println("Task ID " + taskId + " not found.");
    }

    // Method to undo the last added task
    public void undoLastAddedTask() {
        if (lastAddedTask == null) {
            System.out.println("No task to undo.");
            return;
        }

        int idToRemove = lastAddedTask.getId();
        removeTask(idToRemove);
        lastAddedTask = null;
        System.out.println("Last added task removed successfully.");
    }

    // Method to automatically process tasks
    public void processTasks() {
        TaskNode current = head;

        if (current == null) {
            System.out.println("No tasks available for processing.");
            return;
        }

        System.out.println("Processing tasks... (Press Enter to stop)");

        // Create a separate thread to listen for the Enter key being pressed
        Thread stopThread = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            stopProcessing = true; // Set the flag to stop processing
        });

        stopProcessing = false; // Reset the flag before starting
        stopThread.start();

        while (current != null && !stopProcessing) {
            if (!current.task.isCompleted()) { // Only processes incomplete tasks
                System.out.println("Processing Task: " + current.task.getTitle());
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    System.out.println("Processing interrupted.");
                    return;
                }
                current.task.setCompleted(true);
                System.out.println("Task Completed: " + current.task.getTitle());
            }
            current = current.next;
        }

        System.out.println("Processing finished.");
    }
}
