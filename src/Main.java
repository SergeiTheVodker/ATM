import Controllers.Runner;
import Services.CSVReaderService;
import Services.CSVWriterService;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        boolean test = true;
        if(!test){
            Runner runner = new Runner();
            runner.runProgram();
        } else {
            csvReaderTest();
            System.out.println("Done csv reader test");
            csvWriterTest();
            System.out.println("Done csv writer test");
        }
    }

    public static void csvReaderTest(){
        try{
            CSVReaderService csvReaderService = new CSVReaderService("./src/File/test.csv");
            ArrayList<String[]> outputData = csvReaderService.readCSV();
            for(String[] datum : outputData){
                for(String item : datum){
                    System.out.print(item);
                    System.out.print(" ");
                }
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void csvWriterTest(){
        ArrayList<String> veggiesList = new ArrayList<>();
        veggiesList.add("Patatoes,Carrots,Brocolli");
        veggiesList.add("Cabbage,Bok Choy,Onions");
        veggiesList.add("Garlic,Lufa,Peppers");
        CSVWriterService csvWriterService = new CSVWriterService("Veggies",veggiesList);
        csvWriterService.writeCSV();
    }
}