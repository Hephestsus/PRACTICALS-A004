import java.util.Scanner;

public class Q1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // User inputs the number of elements
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        // Create an array of the specified size
        int[] arr = new int[n];

        // User inputs the actual numbers to be sorted
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Perform merge sort on the entire array
        mergeSort(arr, 0, arr.length - 1);

        // Output the sorted array
        System.out.println("Sorted list:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // MergeSort function (recursive)
    public static void mergeSort(int[] arr, int left, int right) {

        // Condition: if the left index is smaller than the right, we can keep dividing
        if (left < right) {

            // Find the middle index of the array
            int mid = (left + right) / 2;

            // Recursively sort the left half of the array
            mergeSort(arr, left, mid);

            // Recursively sort the right half of the array
            mergeSort(arr, mid + 1, right);

            // Merge the two sorted halves back together
            merge(arr, left, mid, right);
        }
    }

    // Function that merges two sorted subarrays into the original array
    public static void merge(int[] arr, int left, int mid, int right) {

        // Calculate the size of the two subarrays
        int n1 = mid - left + 1;   // size of the left subarray
        int n2 = right - mid;      // size of the right subarray

        // Create temporary arrays to hold these subarrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data into the left temporary array
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        // Copy data into the right temporary array
        for (int i = 0; i < n2; i++) {
            R[i] = arr[mid + 1 + i];
        }

        // Indices to traverse the temporary arrays L and R
        int i = 0, j = 0;

        // Index for the original array arr
        int k = left;

        // Merge the arrays L and R back into arr
        while (i < n1 && j < n2) {
            // Take the smaller element from the two and place it in arr
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // If there are any remaining elements in the left array, add them
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // If there are any remaining elements in the right array, add them
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}
