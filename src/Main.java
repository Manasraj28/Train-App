// UC18: Linear Search for Bogie ID (Array-Based Searching)

public class TrainConsistApp {

    // Method to perform Linear Search
    public static boolean linearSearch(String[] bogieIds, String searchKey) {

        // Traverse array sequentially
        for (int i = 0; i < bogieIds.length; i++) {

            // Compare using equals()
            if (bogieIds[i].equals(searchKey)) {
                return true; // Match found (early termination)
            }
        }

        return false; // No match found
    }

    public static void main(String[] args) {

        // Example bogie IDs (unsorted)
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Test searches
        String search1 = "BG309"; // exists
        String search2 = "BG999"; // does not exist
        String search3 = "BG101"; // first element
        String search4 = "BG550"; // last element

        // Perform searches
        System.out.println("Searching for " + search1 + ": " + linearSearch(bogieIds, search1));
        System.out.println("Searching for " + search2 + ": " + linearSearch(bogieIds, search2));
        System.out.println("Searching for " + search3 + ": " + linearSearch(bogieIds, search3));
        System.out.println("Searching for " + search4 + ": " + linearSearch(bogieIds, search4));

        // Single element test
        String[] single = {"BG101"};
        System.out.println("Searching in single-element array: " + linearSearch(single, "BG101"));

        System.out.println("\nProgram continues successfully after searching.");
    }
}