package org.example;
import java.util.Arrays;

public class SelectionSortWithEarlyTermination {

    // Counters for performance metrics
    public static int comparisons = 0;
    public static int swaps = 0;

    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            boolean swapped = false;

            // Find the minimum element in the unsorted part
            for (int j = i + 1; j < n; j++) {
                comparisons++; // Count comparisons
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap if necessary
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
                swaps++; // Count swaps
                swapped = true;
            }

            // Early termination: if no swaps, array is sorted
            if (!swapped) {
                break;
            }
        }
    }

    // Method to test sorting
    public static void testSort(int[] arr) {
        comparisons = 0;
        swaps = 0;
        System.out.println("Original array: " + Arrays.toString(arr));
        long start = System.nanoTime();
        selectionSort(arr);
        long end = System.nanoTime();
        System.out.println("Sorted array:   " + Arrays.toString(arr));
        System.out.println("Comparisons: " + comparisons + ", Swaps: " + swaps);
        System.out.println("Time (ns): " + (end - start));
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args) {
        // Tests
        testSort(new int[]{64, 25, 12, 22, 11}); // random array
        testSort(new int[]{1, 2, 3, 4, 5});      // already sorted
        testSort(new int[]{5, 4, 3, 2, 1});      // reverse order
        testSort(new int[]{2, 3, 2, 1, 1});      // duplicates
        testSort(new int[]{});                    // empty array
        testSort(new int[]{1});                   // single element
    }
}
