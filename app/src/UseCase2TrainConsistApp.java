
    public class UseCase2TrainConsistApp {

        public static void main(String[] args) {

            // Create ArrayList for passenger bogies
            ArrayList<String> bogies = new ArrayList<>();

            // Add bogies
            bogies.add("Sleeper");
            bogies.add("AC Chair");
            bogies.add("First Class");

            System.out.println("After Adding Bogies:");
            System.out.println(bogies);

            // Remove a bogie
            bogies.remove("AC Chair");

            System.out.println("\nAfter Removing AC Chair:");
            System.out.println(bogies);

            // Check existence
            boolean exists = bogies.contains("Sleeper");

            System.out.println("\nIs Sleeper present? " + exists);

            // Final list
            System.out.println("\nFinal Train Consist:");
            System.out.println(bogies);
        }
    }
}
