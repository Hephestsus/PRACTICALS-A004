import java.util.Scanner;
public class Q2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user to input the size of the array
        System.out.print("Enter the number of integers: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        // User must enter an already sorted array (binary search requires sorted data)
        System.out.println("Enter " + n + " sorted integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Ask the user for the value to search in the array
        System.out.print("Enter a number to search for: ");
        int target = scanner.nextInt();

        // Call the binary search function
        int index = binarySearch(arr, target);

        // Print the result to the user
        if (index == -1) {
            System.out.println("Number not found.");
        } else {
            System.out.println("Number found at index: " + index);
        }
    }

    // Binary Search Algorithm
    // Returns the index of the target if found, or -1 if not found
    public static int binarySearch(int[] arr, int target) {

        int left = 0;                 // left boundary of the current search range
        int right = arr.length - 1;   // right boundary of the current search range

        // Continue searching as long as the range is valid
        while (left <= right) {

            // Calculate the middle index of the current search range
            // Using (left + right) / 2 is safe here because numbers are small,
            // but in large systems we should avoid overflow and use:
            // int mid = left + (right - left) / 2;
            int mid = (left + right) / 2;

            // Check if the middle element matches the target
            if (arr[mid] == target) {
                return mid; // target found — return its index
            }

            // If the target is larger than the middle element,
            // the target must be in the right half of the array.
            if (target > arr[mid]) {
                left = mid + 1; // discard the left half
            } else {
                // Otherwise, the target is in the left half
                right = mid - 1; // discard the right half
            }
        }

        // If the loop ended, the element isn't in the array
        return -1;
    }
}
