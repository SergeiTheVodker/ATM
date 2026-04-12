package Services;

import Interfaces.iService;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class CSVWriterService implements iService {
    private File targetFile;
    private String location = "./src/File/";
    private ArrayList<String> content;

    public CSVWriterService(String filename, ArrayList<String> content){
        this.targetFile = new File(location + filename);
        this.content = content;
    }

    public boolean writeCSV(){
        int contentSize = content.size();
        int counter = 0;
        try (FileWriter writer = new FileWriter(targetFile)) {
            for(String line : content){
                writer.append(line);
                if(counter != contentSize){
                    writer.append("\n");
                }
            }
            System.out.println("CSV file created successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}
