package Backend;
import java.io.Serializable;
import java.time.LocalDate;

public class MemberClassRegistration implements Records {
    private String memberID;
    private String classID;
    private String status;
    private LocalDate registrationDate;

    public MemberClassRegistration(String memberID, String classID,LocalDate registrationDate,String status) {
        this.memberID = memberID;
        this.classID = classID;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }



    public String getSearchKey(){
        return this.memberID+"-"+this.classID;
    }
    public String lineRepresentation(){
        return this.memberID + ", " + this.classID + ", " + this.registrationDate.toString() + ", " + this.status;
    }

}
