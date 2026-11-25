import java.util.LinkedList;

public class TaskQueue {
    private LinkedList<Task> urgentQueue = new LinkedList<Task>();
    private LinkedList<Task> routineQueue = new LinkedList<Task>();
    // tasks in batch list get reinserted back at the end of the queue
    private LinkedList<Task> batchQueue = new LinkedList<Task>();

    public TaskQueue() {
    }

    public void addTask(Task newTask, int level) {
        switch (level) {
            case 0:
                batchQueue.add(newTask);
                break;
            case 1:
                routineQueue.add(newTask);
                break;
            case 2:
                urgentQueue.add(newTask);
                break;
            default:
                break;
        }
    }

    public void addTask(Task newTask) {
        // default case if no level is provided
        routineQueue.add(newTask);
    }

    public Task assignTask() {
        // return first a task from urgent queue, if there are any available, else from
        // routine, else from batch
        throw new UnsupportedOperationException();
    }

}
