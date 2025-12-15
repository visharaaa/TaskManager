package taskmanager;

class TaskStack {
    private static class StackNode {
        Task task;
        StackNode next;

        StackNode(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    private StackNode top; // Reference to top of the stack

    public void push(Task task) {
        StackNode newNode = new StackNode(task);
        newNode.next = top;
        top = newNode;
    }

    public Task pop() {
        if (top == null) {
            return null;
        }
        Task task = top.task;
        top = top.next;
        return task;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
