package taskmanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskList taskList = new TaskList();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Task Management System ===");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Manually Mark Task as Completed");
            System.out.println("4. Undo Last Added Task");
            System.out.println("5. Undo Last Removed Task");
            System.out.println("6. View Tasks");
            System.out.println("7. Search Task");
            System.out.println("8. Process Tasks");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    int id;
                    while (true) { // Until a valid task ID is entered
                        System.out.print("Enter Task ID (001-999): ");

                        if (scanner.hasNextInt()) {
                            id = scanner.nextInt();
                            scanner.nextLine();

                            if (id >= 1 && id <= 999) { // Ensure 3-digit long ID at maximum length
                                if (!taskList.isTaskIdExists(id)) {
                                    break;
                                } else {
                                    System.out.println("Error: Task ID already exists! Please enter a unique ID.");
                                }
                            } else {
                                System.out.println("Error: Task ID must be between 001 and 999.");
                            }
                        } else {
                            System.out.println("Error: Please enter a valid number.");
                            scanner.next();
                        }
                    }

                    System.out.print("Enter Task Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Priority (Low, Medium, High): ");
                    String priority;
                    while (true) {
                        priority = scanner.nextLine();
                        if (priority.equalsIgnoreCase("Low") ||
                                priority.equalsIgnoreCase("Medium") ||
                                priority.equalsIgnoreCase("High")) {
                            break;
                        }
                        System.out.println("Invalid priority! Please enter Low, Medium, or High.");
                    }

                    taskList.addTask(new Task(id, title, priority));
                    System.out.println("Task added successfully!");
                    break;


                case 2:
                    // Remove Task
                    System.out.print("Enter Task ID to Remove: ");
                    int removeId = scanner.nextInt();
                    taskList.removeTask(removeId);
                    break;

                case 3:
                    // Mark Task as Completed
                    System.out.print("Enter Task ID to Mark as Completed: ");
                    int completeId = scanner.nextInt();
                    taskList.markTaskCompleted(completeId);
                    break;

                case 4:
                    // Undo Last Added Task
                    taskList.undoLastAddedTask();
                    break;

                case 5:
                    // Undo Last Removed Task
                    taskList.undoLastAction();
                    break;

                case 6:
                    // View Tasks
                    taskList.displayTasks();
                    break;

                case 7:
                    // Search Task by ID or Keyword
                    System.out.println("Search by: 1. Task ID  2. Keyword in Title");
                    int searchChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (searchChoice == 1) {
                        System.out.print("Enter Task ID: ");
                        int searchId = scanner.nextInt();
                        Task foundTask = taskList.searchTask(searchId);
                        if (foundTask != null) {
                            System.out.println("Task Found: " + foundTask);
                        } else {
                            System.out.println("No task found with ID " + searchId);
                        }
                    } else if (searchChoice == 2) {
                        System.out.print("Enter keyword: ");
                        String keyword = scanner.nextLine();
                        taskList.searchTaskByKeyword(keyword);
                    } else {
                        System.out.println("Invalid option.");
                    }
                    break;

                case 8:
                    // Process all tasks
                    taskList.processTasks();
                    break;


                case 9:
                    // Exit the program
                    running = false;
                    System.out.println("Exiting Task Manager. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select a valid option.");
            }

            if (running) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine(); // Wait for user to press enter
            }
        }

        scanner.close();
    }
}

