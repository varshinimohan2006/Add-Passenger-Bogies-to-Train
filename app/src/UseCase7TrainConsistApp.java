import java.util.*;

/**
 * Train Consist Management App - UC7
 * Demonstrates sorting bogies using Comparator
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

    public String toString() {
        return name + " → " + capacity;
    }
}

public class UseCase7TrainConsistApp {

    public static void main(String[] args) {

        // Create list of bogies
        List<Bogie> list = new ArrayList<>();

        // Add bogies
        list.add(new Bogie("Sleeper", 72));
        list.add(new Bogie("AC Chair", 60));
        list.add(new Bogie("First Class", 48));

        System.out.println("Before Sorting:");
        System.out.println(list);

        // Sort using Comparator (by capacity)
        list.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("\nAfter Sorting (Ascending Capacity):");
        for (Bogie b : list) {
            System.out.println(b);
        }
    }
}