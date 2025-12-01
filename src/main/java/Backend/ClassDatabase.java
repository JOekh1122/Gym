package Backend;
import java.util.ArrayList;
import java.io.*;


public class ClassDatabase extends Database {

    public ClassDatabase(String filename) {
        super(filename);
    }

    @Override
    public Classs createRecordFrom(String line) {
        String[] data = line.split(",");
     return new Classs(data[0].trim(), data[1].trim(), data[2].trim(), Integer.parseInt(data[3].trim()), Integer.parseInt(data[4].trim()));
    }




}
