package main.domainModel;
import java.util.ArrayList;
import java.util.LinkedList;

public class TaskQueue {
    private LinkedList<Task> urgentQueue = new LinkedList<Task>();
    private LinkedList<Task> routineQueue = new LinkedList<Task>();
    // tasks in batch list get reinserted back at the end of the queue
    private ArrayList<Task> batchQueue = new ArrayList<Task>();
    private int batchIndex = 0;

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
        Task assigned;
        if (!urgentQueue.isEmpty()) {
            assigned = urgentQueue.pop();
        } else if (!routineQueue.isEmpty()) {
            assigned = routineQueue.pop();
        } else {
            assigned = batchQueue.get(batchIndex);
            if (batchIndex % batchQueue.size() == 0) {
                batchIndex = 0;
            } else {
                batchIndex++;
            }
        }
        return assigned;
    }

}
