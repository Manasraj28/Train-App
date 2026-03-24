import java.util.HashSet; // Importing HashSet class
import java.util.Set;     // Importing Set interface

public class TrainIDManager {
    public static void main(String[] args) {
        // 1. Create a HashSet to store unique Bogie IDs
        // HashSet does not allow duplicate elements
        Set<String> bogieIds = new HashSet<>();

        System.out.println("--- UC3: Unique Bogie ID Tracking (HashSet) ---");

        // 2. Adding unique Bogie IDs
        bogieIds.add("B101");
        bogieIds.add("B102");
        bogieIds.add("B103");

        // 3. Attempting to add duplicate IDs
        // The system should ignore these according to Set rules
        System.out.println("Attempting to add duplicate ID: B101...");
        bogieIds.add("B101");

        System.out.println("Attempting to add duplicate ID: B102...");
        bogieIds.add("B102");

        // 4. Displaying the final set of IDs
        System.out.println("\nFinal List of Unique Bogie IDs:");
        System.out.println(bogieIds);

        // 5. Verifying the count
        System.out.println("Total Unique Bogies Registered: " + bogieIds.size());

        // Note: You might notice the order is different from insertion.
        // HashSet does not guarantee any specific order.
        System.out.println("------------------------------------------------");
    }
}