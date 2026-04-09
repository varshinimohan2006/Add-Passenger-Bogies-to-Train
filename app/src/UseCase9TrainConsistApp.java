import java.util.*;
import java.util.stream.Collectors;

/**
 * Train Consist Management App - UC9
 * Demonstrates grouping bogies using Stream API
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

    @Override
    public String toString() {
        return name + "(" + capacity + ")";
    }
}

public class UseCase9TrainConsistApp {

    public static void main(String[] args) {

        // Create bogie list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("AC Chair", 56));

        System.out.println("All Bogies:");
        System.out.println(bogies);

        // Grouping by bogie name
        Map<String, List<Bogie>> grouped =
                bogies.stream()
                        .collect(Collectors.groupingBy(b -> b.name));

        System.out.println("\nGrouped Bogies:");
        grouped.forEach((key, value) -> {
            System.out.println(key + " -> " + value);
        });
    }
}