 // import necessary classes
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class NutritionFile {


    // read nutrition.csv and print its content using a method named readNutritionFile

    void readNutritionFile(String filePath) {
        // implementation to read and print the CSV file content
         BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

        }
    }
   

   void getSymptomAnalyzer()
   {
  
   // read data from nutrition.csv and analyze symptoms , display
   // the records which has symptoms ending up with ness like weekness , tiredness etc.
         String filePath = "nutrition.csv";
         BufferedReader reader = null;
         try {
              reader = new BufferedReader(new FileReader(filePath));
              String line;
              // skip header
              reader.readLine();
              System.out.println("Deficiencies with symptoms ending with 'ness':");
              while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");
                if (parts.length >= 2) {
                     String deficiency = parts[0];
                     String symptoms = parts[1];
                    //  System.out.println(symptoms);
                     String[] symptomList = symptoms.split(" ");
                     for (String symptom : symptomList) {
                          if (symptom.endsWith("ness")) {
                            System.out.println("- " + deficiency + ": " + symptoms);
                            break;
                          }
                     }
                }
              }
         } catch (IOException e) {
              e.printStackTrace();
         } finally {
              if (reader != null) {
                try {
                     reader.close();
                } catch (IOException e) {
                     e.printStackTrace();
                }
              }
         }  
       

   }

    
    public static void main(String[] args) {
        // create an object of NutritionFile and call readNutritionFile method
        NutritionFile nutritionFile = new NutritionFile();
      //  nutritionFile.readNutritionFile("nutrition.csv");
        nutritionFile.getSymptomAnalyzer();

    }

}
