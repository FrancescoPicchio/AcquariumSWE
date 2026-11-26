//Admin is an Observer of Sensors and a Subject for Maintainers
public class Admin extends User implements Subject, Observer {

    public Admin(int id, String name, String surname) {
        super(id, name, surname);
    }

    public void createTask() {
        throw new UnsupportedOperationException();
    }

    public void createTicket() {
        notifyObservers();
        throw new UnsupportedOperationException();
    }

    @Override
    public void addObserver(Observer newObserver) {
        listOfObservers.add(newObserver);
    }

    @Override
    public void removeObserver(Observer targetObserver) {
        listOfObservers.remove(targetObserver);
    }

    @Override
    public void notifyObservers() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void update(Object data) {
        // TODO implement action that Admin must take when notified by Sensor
        throw new UnsupportedOperationException();
    }
}
