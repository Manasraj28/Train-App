import java.util.Arrays;

// UC20: Exception Handling During Search Operations

public class TrainConsistApp {

    // Binary Search with validation
    public static boolean searchBogie(String[] bogieIds, String searchKey) {

        // Defensive programming: fail-fast if no bogies exist
        if (bogieIds == null || bogieIds.length == 0) {
            throw new IllegalStateException("Cannot search: No bogies are present in the train.");
        }

        // Example using binary search (assume sorted)
        Arrays.sort(bogieIds);
        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = searchKey.compareTo(bogieIds[mid]);
            if (cmp == 0) {
                return true; // Found
            } else if (cmp < 0) {
                high = mid - 1; // Search left
            } else {
                low = mid + 1; // Search right
            }
        }

        return false; // Not found
    }

    public static void main(String[] args) {

        // Example bogie arrays
        String[] emptyArray = {};
        String[] bogieIds = {"BG101", "BG205", "BG309"};

        String search1 = "BG101"; // exists
        String search2 = "BG999"; // does not exist

        // Test 1: Exception on empty array
        try {
            System.out.println("Searching in empty array...");
            searchBogie(emptyArray, search1);
        } catch (IllegalStateException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Test 2: Search allowed when data exists
        try {
            System.out.println("\nSearching in populated array...");
            boolean found1 = searchBogie(bogieIds, search1);
            boolean found2 = searchBogie(bogieIds, search2);
            System.out.println("Search for " + search1 + ": " + found1);
            System.out.println("Search for " + search2 + ": " + found2);
        } catch (IllegalStateException e) {
            System.out.println("Unexpected exception: " + e.getMessage());
        }

        // Test 3: Single element array
        String[] single = {"BG101"};
        boolean foundSingle = searchBogie(single, "BG101");
        System.out.println("\nSingle element search: " + foundSingle);

        System.out.println("\nProgram continues safely after search operations.");
    }
}