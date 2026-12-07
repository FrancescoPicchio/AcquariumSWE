package main.domainModel;

public class Sensor implements Subject {
    private int id;
    private int lastMeasurement; // TODO maybe make a Measurement class
    private Exhibit associatedExhibit;

    public Sensor(int id, Exhibit associatedExhibit, Admin admin) {
        this.id = id;
        this.associatedExhibit = associatedExhibit;
        addObserver(admin);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLastMeasurement() {
        return lastMeasurement;
    }

    public void setLastMeasurement(int lastMeasurement) {
        this.lastMeasurement = lastMeasurement;
    }

    public Exhibit getAssociatedExhibit() {
        return associatedExhibit;
    }

    public void setAssociatedExhibit(Exhibit associatedExhibit) {
        this.associatedExhibit = associatedExhibit;
    }

    @Override
    public void addObserver(Observer newObserver) {
        if (newObserver instanceof Admin) {
            listOfObservers.add(newObserver);
        } else {
            System.out.println("Sensor can only have Admin as an Observer");
        }
    }

    @Override
    public void notifyObservers() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void removeObserver(Observer targetObserver) {
        listOfObservers.remove(targetObserver);
    }

}
