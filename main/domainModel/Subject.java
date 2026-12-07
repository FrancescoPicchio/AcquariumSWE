package main.domainModel;
import java.util.LinkedList;

public interface Subject {
    final LinkedList<Observer> listOfObservers = new LinkedList<Observer>();

    public void notifyObservers();

    void addObserver(Observer newObserver);

    void removeObserver(Observer targetObserver);
}
