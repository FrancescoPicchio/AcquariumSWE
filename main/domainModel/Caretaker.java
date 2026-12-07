package main.domainModel;

public class Caretaker extends User {
    Task currentTask;
    TaskQueue queue;

    public Caretaker(int id, String name, String surname, TaskQueue queue) {
        super(id, name, surname);
        this.queue = queue;
    }

    public void getNewTask() {
        currentTask = queue.assignTask();
    }
}
