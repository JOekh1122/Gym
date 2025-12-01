package Backend;
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class MemberClassRegistrationDatabase extends Database {
    
    public MemberClassRegistrationDatabase(String filename) {
        super(filename);
    }

    @Override
    public MemberClassRegistration createRecordFrom(String line) {
     String[] data = line.split(",");
   return new MemberClassRegistration(data[0].trim(), data[1].trim(),LocalDate.parse(data[2].trim()), data[3].trim());
    }


}

