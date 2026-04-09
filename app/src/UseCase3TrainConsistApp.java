import java.util.HashSet;

/**
 * Train Consist Management App - UC3
 * Demonstrates uniqueness of bogie IDs using HashSet
 *
 * @author Varshini
 * @version 1.0
 */

public class UseCase3TrainConsistApp {

    public static void main(String[] args) {

        // Create HashSet for bogie IDs
        HashSet<String> bogieIds = new HashSet<>();

        // Add bogie IDs (with duplicates)
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        // Display unique bogie IDs
        System.out.println("Unique Bogie IDs:");
        System.out.println(bogieIds);

    }
}
