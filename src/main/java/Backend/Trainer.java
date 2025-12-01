package Backend;
import java.io.Serializable;

public class Trainer extends Person implements Records {
    private String trainerId;
    private String speciality;
 public Trainer(String trainerId,String name,String email, String speciality,String phoneNumber) {
     super(name,email,phoneNumber);
     this.trainerId = trainerId;
     this.speciality = speciality;
 }

    @Override
    public String lineRepresentation() {
        return this.trainerId + ", " + this.getName() + ", " +this.getEmail()+", "+this.speciality + ", " + this.getPhoneNumber();
    }

    @Override
    public String getSearchKey() {
        return trainerId;
    }
}
