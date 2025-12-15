package taskmanager;

public class TaskNode {
    Task task;
    TaskNode next; // A reference to the next node

    public TaskNode(Task task) {
        this.task = task;
        this.next = null; // Initially, there's no next node therefore it is set to null
    }
}



