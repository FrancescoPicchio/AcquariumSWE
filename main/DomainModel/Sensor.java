public class Sensor {
    private int id;
    private int lastMeasurement; // TODO maybe make a Measurement class
    private Exhibit associatedExhibit;
    private Admin admin;

    public Sensor(int id, Exhibit associatedExhibit, Admin admin) {
        this.id = id;
        this.associatedExhibit = associatedExhibit;
        this.admin = admin;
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

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

}
