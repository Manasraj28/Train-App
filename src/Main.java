import java.util.Arrays;

// UC17: Sort Bogie Names Using Arrays.sort()

public class TrainConsistApp {

    public static void main(String[] args) {

        // Example bogie names
        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        System.out.println("Original Bogie Names:");
        System.out.println(Arrays.toString(bogieNames));

        // Sorting using built-in method
        Arrays.sort(bogieNames);

        System.out.println("\nSorted Bogie Names:");
        System.out.println(Arrays.toString(bogieNames));

        // Additional test cases

        // Unsorted input
        String[] unsorted = {"Luxury", "General", "Sleeper", "AC Chair"};
        Arrays.sort(unsorted);
        System.out.println("\nUnsorted Input Sorted:");
        System.out.println(Arrays.toString(unsorted));

        // Already sorted
        String[] sorted = {"AC Chair", "First Class", "General"};
        Arrays.sort(sorted);
        System.out.println("\nAlready Sorted Array:");
        System.out.println(Arrays.toString(sorted));

        // Duplicate values
        String[] duplicates = {"Sleeper", "AC Chair", "Sleeper", "General"};
        Arrays.sort(duplicates);
        System.out.println("\nDuplicate Bogie Names Sorted:");
        System.out.println(Arrays.toString(duplicates));

        // Single element
        String[] single = {"Sleeper"};
        Arrays.sort(single);
        System.out.println("\nSingle Element Array:");
        System.out.println(Arrays.toString(single));

        System.out.println("\nProgram continues successfully after sorting.");
    }
}