package Backend;
import java.util.ArrayList;

public class AdminRole {
    private TrainerDatabase database=new TrainerDatabase("Trainers.txt");

    public AdminRole() {
      database.readFromFile();
    }

    public void addTrainer(String trainerId, String name, String email, String speciality, String phoneNumber)
    {
        Trainer trainer = new Trainer(trainerId,name,email,speciality,phoneNumber);
            this.database.insertRecord(trainer);
    }
    public ArrayList<Trainer> getListOfTrainers()
    {
         ArrayList<Trainer> trainers=new ArrayList<>();
         for(Records record:database.returnAllRecords())
         {
             trainers.add((Trainer)record);
         }
         return trainers;
    }
    public void removeTrainer(String key)
    {
        this.database.deleteRecord(key);
        
    }
    public void logout()
    {
        this.database.saveToFile();
    }
}
