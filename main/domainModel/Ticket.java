package main.domainModel;

public class Ticket {
    private int id;
    private Sensor associatedSensor;
    // TODO add either an enum or some booleans to describe the status

    public Ticket(int id, Sensor associatedSensor) {
        this.id = id;
        this.associatedSensor = associatedSensor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Sensor getAssociatedSensor() {
        return associatedSensor;
    }

    public void setAssociatedSensor(Sensor associatedSensor) {
        this.associatedSensor = associatedSensor;
    }

}
