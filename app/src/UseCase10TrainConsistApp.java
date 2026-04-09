import java.util.*;

/**
 * Train Consist Management App - UC10
 * Demonstrates total seat calculation using Stream reduce()
 *
 * @author Varshini
 * @version 1.0
 */

class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class UseCase10TrainConsistApp {

    public static void main(String[] args) {

        // Create bogie list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));

        // Stream reduce (sum of capacities)
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)        // extract capacity
                .reduce(0, Integer::sum);   // sum all

        System.out.println("Total Seating Capacity: " + totalSeats);
    }
}
