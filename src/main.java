import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistManager {
    public static void main(String[] args) {
        // UC5: Using LinkedHashSet to maintain insertion order while ensuring uniqueness
        Set<String> trainFormation = new LinkedHashSet<>();

        System.out.println("--- Train Consist Management System (UC5) ---");

        // 1. Attaching bogies in a specific sequence
        System.out.println("Attaching: Engine");
        trainFormation.add("Engine");

        System.out.println("Attaching: Sleeper Bogie (S1)");
        trainFormation.add("Sleeper Bogie (S1)");

        System.out.println("Attaching: Cargo Bogie (C1)");
        trainFormation.add("Cargo Bogie (C1)");

        System.out.println("Attaching: Guard Van");
        trainFormation.add("Guard Van");

        // 2. Attempting to attach a duplicate bogie
        // In a real yard, you can't have the same physical bogie in two places!
        System.out.println("\nAttempting to attach duplicate: Sleeper Bogie (S1)...");
        boolean isAdded = trainFormation.add("Sleeper Bogie (S1)");

        if (!isAdded) {
            System.out.println("ALARM: Duplicate attachment rejected! Bogie S1 is already in the consist.");
        }

        // 3. Displaying the final formation
        System.out.println("\n--- Final Train Formation (Order Preserved) ---");
        System.out.println(trainFormation);

        // Demonstrating iteration order
        System.out.print("Physical Sequence: ");
        for (String bogie : trainFormation) {
            System.out.print("[" + bogie + "] <-> ");
        }
        System.out.println("END");
    }
}