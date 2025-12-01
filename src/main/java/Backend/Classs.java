package Backend;
public class Classs implements Records{
 private String classsID;
 private String classsName;
 private String trainerID;
 private int duration;
 private int availableSeats;

    public Classs(String classID, String trainerID, String className, int duration, int availableSeats) {
        this.classsID = classID;
        this.trainerID = trainerID;
        this.classsName = className;
        this.duration = duration;
        this.availableSeats = availableSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    public String lineRepresentation()
    {
        return classsID + ", " + classsName + ", " + trainerID + ", " + duration + ", " + availableSeats ;
    }
    public String getSearchKey()
    {
        return this.classsID;
    }
}
