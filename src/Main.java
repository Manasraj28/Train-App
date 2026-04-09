// UC16: Sort Passenger Bogies by Capacity using Bubble Sort

public class TrainConsistApp {

    // Method to perform Bubble Sort
    public static void bubbleSort(int[] capacities) {
        int n = capacities.length;

        // Outer loop for passes
        for (int i = 0; i < n - 1; i++) {

            // Inner loop for comparisons
            for (int j = 0; j < n - i - 1; j++) {

                // Compare adjacent elements
                if (capacities[j] > capacities[j + 1]) {

                    // Swap logic
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }
    }

    // Method to display array
    public static void display(int[] capacities) {
        for (int cap : capacities) {
            System.out.print(cap + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Example passenger bogie capacities
        int[] capacities = {72, 56, 24, 70, 60};

        System.out.println("Original Capacities:");
        display(capacities);

        // Sorting using Bubble Sort
        bubbleSort(capacities);

        System.out.println("Sorted Capacities:");
        display(capacities);

        // Additional test cases

        // Already sorted
        int[] sortedArray = {24, 56, 60, 70, 72};
        bubbleSort(sortedArray);
        System.out.println("Already Sorted Array:");
        display(sortedArray);

        // Duplicate values
        int[] duplicateArray = {72, 56, 56, 24};
        bubbleSort(duplicateArray);
        System.out.println("Duplicate Values Sorted:");
        display(duplicateArray);

        // Single element
        int[] singleElement = {50};
        bubbleSort(singleElement);
        System.out.println("Single Element Array:");
        display(singleElement);

        // All equal values
        int[] equalValues = {40, 40, 40};
        bubbleSort(equalValues);
        System.out.println("All Equal Values:");
        display(equalValues);

        System.out.println("\nProgram continues successfully after sorting.");
    }
}