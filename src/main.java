import java.util.LinkedList; // Importing LinkedList class

public class TrainSequenceManager {
    public static void main(String[] args) {
        // 1. Create a LinkedList to represent the physical train consist
        LinkedList<String> trainConsist = new LinkedList<>();

        System.out.println("--- UC4: Train Consist Chaining (LinkedList) ---");

        // 2. Add initial bogies using addLast (standard coupling)
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("Cargo");
        trainConsist.add("Guard Coach");

        System.out.println("Initial Train Sequence: " + trainConsist);

        // 3. Insert a Pantry Car at a specific position (Index 2)
        // This simulates adding a bogie in the middle of the train
        System.out.println("\nAction: Inserting 'Pantry Car' at position 2...");
        trainConsist.add(2, "Pantry Car");
        System.out.println("After Insertion: " + trainConsist);

        // 4. Remove the First and Last bogies
        // Simulating detaching the Engine and the Guard Coach
        System.out.println("\nAction: Detaching the Engine (First) and Guard Coach (Last)...");
        trainConsist.removeFirst();
        trainConsist.removeLast();

        // 5. Display the final ordered consist
        System.out.println("Final Operational Consist: " + trainConsist);
        System.out.println("Current Bogie Count: " + trainConsist.size());

        System.out.println("------------------------------------------------");
    }
}