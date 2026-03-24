import java.util.HashMap;
import java.util.Map;

public class TrainCapacityManager {
    public static void main(String[] args) {
        // UC6: Using HashMap to map Bogie Names (String) to their Capacities (Integer)
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        System.out.println("--- Train Consist Management System (UC6) ---");
        System.out.println("Initializing Bogie Capacity Registry...\n");

        // 1. Mapping bogies to their respective capacities using put()
        // Format: put(Key, Value)
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair Car", 56);
        bogieCapacityMap.put("First Class", 24);
        bogieCapacityMap.put("General", 90);
        bogieCapacityMap.put("Cargo-Rectangular", 1000); // Capacity in quintals/kg

        // 2. Demonstrating Fast Lookup
        String searchBogie = "Sleeper";
        if (bogieCapacityMap.containsKey(searchBogie)) {
            System.out.println("Quick Lookup: The capacity of '" + searchBogie + "' is " + bogieCapacityMap.get(searchBogie) + " seats.");
        }

        // 3. Iterating through the Map using entrySet()
        // This allows us to access both the Key and Value in a single loop
        System.out.println("\n--- Full Bogie Capacity List ---");
        System.out.printf("%-20s | %-10s\n", "Bogie Type", "Capacity");
        System.out.println("------------------------------------------");

        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.printf("%-20s | %-10d\n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nRegistry update complete. System ready for analytics.");
    }
}