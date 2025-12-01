package Backend;
import java.io.*;

import java.util.ArrayList;

public class MemberDatabase extends Database {

    
    public MemberDatabase(String filename) {
        super(filename);
    }

    
    
    
    @Override
   public Member createRecordFrom(String line) {
    String[] data = line.split(",");
    return new Member( data[0].trim(), data[1].trim(),data[2].trim(), data[3].trim(),data[4].trim(), data[5].trim());
    }




}
