package Services;

import Interfaces.iService;

import java.io.*;
import java.util.ArrayList;

public class CSVReaderService implements iService {
    private BufferedReader fileReader;

    /*
    * Constructor takes in file path of the CSV
    * */
    public CSVReaderService(String filePath) throws Exception {
        try{
            System.out.println("Working Directory: " + System.getProperty("user.dir"));
            this.fileReader = new BufferedReader(new FileReader(filePath));
        }catch(FileNotFoundException e){
            throw new Exception(e.getMessage());
        }
    }

    /*
    *  Reads from  csv file transfers to string arraylist
    * */
    public ArrayList<String[]> readCSV() throws IOException {
        String row;
        ArrayList<String[]> outputData = new ArrayList<String[]>();
        try{
            while((row = fileReader.readLine()) != null){
                String[] data = row.split(",");
                outputData.add(data);
            }
        }catch (IOException e){
            System.out.println("Error: " + e);
        }
        return outputData;
    }
}
