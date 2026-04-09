import java.util.ArrayList;
import java.util.List;

/**
 * Train Consist Management App - UC12
 * Safety Compliance Check for Goods Bogies
 */
class GoodsBogie {
    String type;
    String cargo;

    GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return type + " -> " + cargo;
    }
}

public class UseCase12SafetyCheck {

    public static void main(String[] args) {

        // Create list of goods bogies
        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Cylindrical", "Petroleum")); // valid
        bogies.add(new GoodsBogie("Rectangular", "Coal"));      // valid
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum")); // valid

        // Safety Check using allMatch
        boolean isSafe = bogies.stream().allMatch(b ->
                (!b.type.equals("Cylindrical")) || b.cargo.equals("Petroleum")
        );

        // Display result
        System.out.println("Goods Bogies:");
        bogies.forEach(System.out::println);

        if (isSafe) {
            System.out.println("\nTrain is SAFE ✅");
        } else {
            System.out.println("\nTrain is UNSAFE ❌");
        }
    }
}