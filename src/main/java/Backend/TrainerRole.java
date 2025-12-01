package Backend;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class TrainerRole {
    MemberDatabase memberdatabase = new MemberDatabase("Members.txt");
    ClassDatabase classdatabase = new ClassDatabase("Class.txt");
    MemberClassRegistrationDatabase registrationdatabase = new MemberClassRegistrationDatabase("Registration.txt");

    public TrainerRole() {
        memberdatabase.readFromFile();
        classdatabase.readFromFile();
        registrationdatabase.readFromFile();
    }

    public void addMember(String memmberID, String name, String membershipType, String email, String phoneNumber, String status)
{
    Member member = new Member(memmberID,name,membershipType,email,phoneNumber,status);
    memberdatabase.insertRecord(member);
}
public ArrayList<Member> getListOfMembers()
{
    ArrayList<Member> members=new ArrayList<>();
    for(Records record:memberdatabase.returnAllRecords())
    {
        members.add((Member)record);
    }
    return members;
}
public void addClass(String classID,String className,String trainerID,int duration,int Maxparticipants)
{
    Classs clazz = new Classs(classID,trainerID,className,duration,Maxparticipants);
    classdatabase.insertRecord(clazz);
}
public ArrayList<Classs> getListOfClasses()
{
    ArrayList<Classs> classses=new ArrayList<>();
    for(Records i:classdatabase.returnAllRecords())
    {
        classses.add((Classs)i);
    }
    return classses;

}
public boolean registerMemberForClass(String memberID, String classID, LocalDate registrationDate) {

        if (!classdatabase.contains(classID) || !memberdatabase.contains(memberID)) {
            return false;
        }
        Classs clazz = (Classs) classdatabase.getRecord(classID);
         if(registrationdatabase.contains(memberID+"-"+classID))
             return false;
        if (clazz.getAvailableSeats() > 0) {
            MemberClassRegistration registration = new MemberClassRegistration(memberID, classID, registrationDate, "active");
            registrationdatabase.insertRecord(registration);
            clazz.setAvailableSeats(clazz.getAvailableSeats() - 1);

            return true;
        } else {
            return false;
        }
    }

    public boolean cancelRegistration(String memberID, String classID)
{
    if(registrationdatabase.contains(memberID+"-"+classID))
    {
        MemberClassRegistration registration=(MemberClassRegistration) registrationdatabase.getRecord(memberID+"-"+classID);
      //if(!registrationdatabase.contains(registration.getSearchKey())) return false;
     
          LocalDate registrationdate=registration.getRegistrationDate();
          LocalDate Now=LocalDate.now();
          Period period=Period.between(registrationdate,Now);
          if(period.getDays()<=3)
          {
              //registration.setStatus("canceled");
              registrationdatabase.deleteRecord(registration.getSearchKey());
              Classs clazz=(Classs) classdatabase.getRecord(classID);
              clazz.setAvailableSeats(clazz.getAvailableSeats()+1);
              return true;

          }
          else return false;
      }
    
    else return false;
}
public ArrayList<MemberClassRegistration> getListOfRegistrations()
{
   ArrayList<MemberClassRegistration> registrations=new ArrayList<>();
   for(Records i:registrationdatabase.returnAllRecords())
   {
       registrations.add((MemberClassRegistration) i);
   }
   return registrations;
}
public void logout()
{
    memberdatabase.saveToFile();
    classdatabase.saveToFile();
    registrationdatabase.saveToFile();
}
}
