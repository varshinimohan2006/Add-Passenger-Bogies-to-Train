import java.util.HashMap;
import java.util.Map;

/**
 * Train Consist Management App - UC6
 * Demonstrates mapping bogies to their capacity using HashMap
 *
 * @author Varshini
 * @version 1.0
 */

public class UseCase6TrainConsistApp {

    public static void main(String[] args) {

        // Create HashMap for bogie-capacity mapping
        HashMap<String, Integer> bogieCapacity = new HashMap<>();

        // Insert bogies with capacity
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 60);
        bogieCapacity.put("First Class", 48);

        // Display bogie capacity
        System.out.println("Bogie Capacity Details:");

        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}