package Backend;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.Record;
import java.util.ArrayList;

public abstract class Database  {
    private ArrayList<Records> records;
    private String filename;
    
    
                           

    public Database(String filename) {
        this.filename = filename;
        this.records = new ArrayList<>();
         
    }
    
                              

    public abstract Records createRecordFrom(String line);


    public void readFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // Skip empty lines
                }
                Records record = createRecordFrom(line);
                if (record != null) {
                    records.add(record);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }


    public ArrayList<Records> returnAllRecords() {
        return new ArrayList<>(records);
    }

    
   public boolean contains(String key) {                        
    for (int i = 0; i < records.size(); i++) {
        if (records.get(i).getSearchKey().equals(key)) {
                                  return true; 
                                                      }
                                             }
                 return false; 
                                        }
   
   
    public Records getRecord(String key) {
       for (int i = 0; i < records.size(); i++)  {
        Records record = records.get(i);
        if (record.getSearchKey().equals(key)){
           
            
            return record; 
                                             }
                                              }
                    return null; 
                  }


   
    public void insertRecord(Records record) {
         if (!contains(record.getSearchKey())) {
            records.add(record);
            //saveToFile();
        } else {
            System.out.println("Record With the Key " +record.getSearchKey()+" Is already Exists.......");
        }
    }

    
    
    
   public void deleteRecord(String key) {
        if (contains(key)) {
            System.out.println("Record Deleted successfully");
            records.remove(getRecord(key));
           // saveToFile();
        } else {
            System.out.println("Can't delete nonexistent record");
            System.exit(-1);
        }
 
}


   
   public void saveToFile() {                 
    try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
       
        for (int i = 0; i < records.size(); i++) {
            Records record = records.get(i);

            writer.write(record.lineRepresentation());
            writer.newLine();
        }

        writer.close(); 
    } catch (IOException e) {
        System.out.println("Error writing to file: " + e.getMessage());
    }
}

}
