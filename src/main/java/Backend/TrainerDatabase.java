package Backend;
import java.io.*;
import java.util.ArrayList;

public class TrainerDatabase extends Database {

    
    public TrainerDatabase(String filename) {
        super(filename);
    }

  
    
    
    @Override
    public Trainer createRecordFrom(String line) {
        String[] data = line.split(",");
        return new Trainer(data[0].trim(), data[1].trim(), data[2].trim(), data[3].trim(), data[4].trim());
    }


    
    

}
