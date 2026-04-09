import java.util.LinkedHashSet;

/**
 * Train Consist Management App - UC5
 * Demonstrates maintaining insertion order with uniqueness using LinkedHashSet
 *
 * @author Varshini
 * @version 1.0
 */

public class UseCase5TrainConsistApp {

    public static void main(String[] args) {

        // Create LinkedHashSet for train formation
        LinkedHashSet<String> train = new LinkedHashSet<>();

        // Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // Add duplicate bogie
        train.add("Sleeper"); // duplicate

        // Display formation
        System.out.println("Final Train Formation:");
        System.out.println(train);
    }
}