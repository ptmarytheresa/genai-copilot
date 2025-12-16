import java.util.*;

class NutritionDeficiency {

    String name;
    List<String> symptoms;

    NutritionDeficiency(String name, List<String> symptoms) {
        this.name = name;
        this.symptoms = symptoms;
    }
}

public class NutritionAnalyzer {

    public static void main(String[] args) {

        // Step 1: Create list of nutrition deficiencies
        List<NutritionDeficiency> deficiencies = new ArrayList<>();

        deficiencies.add(new NutritionDeficiency(
                "Iron Deficiency",
                Arrays.asList("fatigue", "weakness", "dizziness")
        ));

        deficiencies.add(new NutritionDeficiency(
                "Calcium Deficiency",
                Arrays.asList("bone pain", "muscle cramps", "weak bones")
        ));

        deficiencies.add(new NutritionDeficiency(
                "Protein Deficiency",
                Arrays.asList("muscle loss", "low energy", "slow healing")
        ));

        // Step 2: Given symptom (input)
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a symptom: ");
        String givenSymptom = scanner.nextLine();

        // Step 3: Traverse, filter, and print related deficiency
        System.out.println("Given Symptom: " + givenSymptom);
        System.out.println("Possible Nutrition Deficiency:");

        // use java8 to filter and print
        boolean found = deficiencies.stream()
            .anyMatch(deficiency -> deficiency.symptoms.contains(givenSymptom));

        if (found) {
            deficiencies.stream()
                .filter(deficiency -> deficiency.symptoms.contains(givenSymptom))
                .forEach(deficiency -> System.out.println("- " + deficiency.name));
        }

        if (!found) {
            System.out.println("No matching deficiency found.");
        }

        scanner.close();
    }
}
