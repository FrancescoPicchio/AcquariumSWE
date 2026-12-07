package main.domainModel;

public class Exhibit {
    private int id;
    private String exhibitType;
    private int numberOfAnimals;

    public Exhibit(int numberOfAnimals, int id, String exhibitType) {
        this.numberOfAnimals = numberOfAnimals;
        this.id = id;
        this.exhibitType = exhibitType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getExhibitType() {
        return exhibitType;
    }

    public void setExhibitType(String exhibitType) {
        this.exhibitType = exhibitType;
    }

    public int getNumberOfAnimals() {
        return numberOfAnimals;
    }

    public void setNumberOfAnimals(int numberOfAnimals) {
        this.numberOfAnimals = numberOfAnimals;
    }

}
