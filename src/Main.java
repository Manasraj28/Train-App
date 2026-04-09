import java.util.Arrays;

// UC19: Binary Search for Bogie ID (Optimized Searching)

public class TrainConsistApp {

    // Binary Search method
    public static boolean binarySearch(String[] sortedBogieIds, String searchKey) {
        int low = 0;
        int high = sortedBogieIds.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = searchKey.compareTo(sortedBogieIds[mid]);

            if (cmp == 0) {
                return true; // Found
            } else if (cmp < 0) {
                high = mid - 1; // Search left half
            } else {
                low = mid + 1; // Search right half
            }
        }
        return false; // Not found
    }

    public static void main(String[] args) {

        // Unsorted bogie IDs example (must be sorted before binary search)
        String[] bogieIdsUnsorted = {"BG309", "BG101", "BG550", "BG205", "BG412"};

        // Sort first to satisfy binary search precondition
        Arrays.sort(bogieIdsUnsorted);

        System.out.println("Sorted Bogie IDs:");
        System.out.println(Arrays.toString(bogieIdsUnsorted));

        // Test cases
        String[] testSearches = {"BG309", "BG999", "BG101", "BG550", "BG101"};

        for (String key : testSearches) {
            boolean found = binarySearch(bogieIdsUnsorted, key);
            System.out.printf("Searching for %s: %s%n", key, found);
        }

        // Single element array
        String[] single = {"BG101"};
        System.out.println("Single element search: " + binarySearch(single, "BG101"));

        // Empty array
        String[] empty = {};
        System.out.println("Empty array search: " + binarySearch(empty, "BG101"));

        System.out.println("\nProgram continues successfully after binary searching.");
    }
}