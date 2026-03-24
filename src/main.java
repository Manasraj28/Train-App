import java.util.ArrayList; // Importing ArrayList class

public class TrainConsistManager {
    public static void main(String[] args) {
        // 1. Create an ArrayList to store passenger bogies
        ArrayList<String> passengerBogies = new ArrayList<>();

        System.out.println("--- UC2: Train Consist Management (Passenger Bogies) ---");

        // 2. Add Bogies (Create Operation)
        // ArrayList maintains insertion order: Engine -> Sleeper -> AC Chair -> First Class
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Initial Train Consist: " + passengerBogies);

        // 3. Check Existence (Read Operation)
        String searchBogie = "Sleeper";
        if (passengerBogies.contains(searchBogie)) {
            System.out.println("Status: " + searchBogie + " is attached to the train.");
        } else {
            System.out.println("Status: " + searchBogie + " is NOT found in the consist.");
        }

        // 4. Remove a Bogie (Delete Operation)
        // Let's simulate detaching the 'AC Chair' bogie
        String removedBogie = "AC Chair";
        passengerBogies.remove(removedBogie);
        System.out.println("Action: Detaching " + removedBogie + "...");

        // 5. Print Final State
        System.out.println("Updated Train Consist: " + passengerBogies);
        System.out.println("Total Bogies Attached: " + passengerBogies.size());

        System.out.println("-------------------------------------------------------");
    }
}