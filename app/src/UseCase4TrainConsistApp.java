import java.util.LinkedList;

/**
 * Train Consist Management App - UC4
 * Demonstrates ordered bogie management using LinkedList
 *
 * @author Varshini
 * @version 1.0
 */

public class UseCase4TrainConsistApp {

    public static void main(String[] args) {

        // Create LinkedList for train consist
        LinkedList<String> train = new LinkedList<>();

        // Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("AC");
        train.add("Cargo");
        train.add("Guard");

        System.out.println("Initial Train Consist:");
        System.out.println(train);

        // Insert Pantry Car at position 2
        train.add(2, "Pantry");

        System.out.println("\nAfter Adding Pantry at position 2:");
        System.out.println(train);

        // Remove first and last bogie
        train.removeFirst();
        train.removeLast();

        System.out.println("\nAfter Removing First and Last:");
        System.out.println(train);

        // Final consist
        System.out.println("\nFinal Train Consist:");
        System.out.println(train);
    }
}