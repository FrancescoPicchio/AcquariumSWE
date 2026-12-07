package main.domainModel;

public class Task {
    private int id;
    private Exhibit associatedExhibit;
    // TODO add either an enum or some booleans to describe the status

    public Task(int id, Exhibit associatedExhibit) {
        this.id = id;
        this.associatedExhibit = associatedExhibit;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Exhibit getAssociatedExhibit() {
        return associatedExhibit;
    }

    public void setAssociatedExhibit(Exhibit associatedExhibit) {
        this.associatedExhibit = associatedExhibit;
    }

}
