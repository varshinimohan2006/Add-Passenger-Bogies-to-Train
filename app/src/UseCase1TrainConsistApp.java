import java.util.ArrayList;
import java.util.List;

/**
 * Train Consist Management App - UC1
 * Initializes train and displays initial summary
 *
 * @author Varshini
 * @version 1.0
 */

public class UseCase1TrainConsistApp {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // Initialize empty train consist
        List<String> train = new ArrayList<>();

        // Display initial bogie count
        System.out.println("\nTrain initialized successfully.");
        System.out.println("Initial number of bogies: " + train.size());

    }
}