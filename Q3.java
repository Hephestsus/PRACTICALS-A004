import java.util.*;

public class Q3 {

        // Method to build the LPS (Longest Prefix Suffix) array.
        // LPS[i] represents the length of the longest proper prefix of pattern[0..i]
        // which is also a suffix of that same substring.
        private static int[] buildLPS(String pattern) {
            int[] lps = new int[pattern.length()];  // Array that will store LPS values
            int j = 0;  // Length of the current matching prefix
            int i = 1;  // Start from index 1 because LPS[0] is always 0

            // Build the LPS array by scanning through the pattern
            while (i < pattern.length()) {

                // If characters match, we extend the known prefix-suffix length
                if (pattern.charAt(i) == pattern.charAt(j)) {
                    j++;               // Increase the length of the matching prefix
                    lps[i] = j;        // Store the updated value in the LPS array
                    i++;               // Move to the next character in the pattern
                } else {
                    // If characters do not match
                    if (j != 0) {
                        // Instead of starting from scratch, we fall back using LPS
                        // This allows skipping unnecessary comparisons
                        j = lps[j - 1];
                    } else {
                        // If j == 0, there is no prefix to fall back to
                        lps[i] = 0;    // LPS value is zero at this point
                        i++;           // Move forward in the pattern
                    }
                }
            }
            return lps;  // Return the completed LPS array
        }

        // Method that performs KMP substring search
        // It prints all starting positions where the pattern occurs in the text
        private static void kmpSearch(String text, String pattern) {

            // Precompute LPS array for the pattern to optimize search
            int[] lps = buildLPS(pattern);
            int i = 0;  // Pointer for iterating through the main text
            int j = 0;  // Pointer for iterating through the pattern

            System.out.println("Match positions:");

            // Loop through the main text
            while (i < text.length()) {

                // Case 1: Characters match → move both pointers forward
                if (text.charAt(i) == pattern.charAt(j)) {
                    i++;
                    j++;
                }

                // If j reached the pattern length → pattern fully matched
                if (j == pattern.length()) {
                    // Print the starting index of the match
                    System.out.println("Found at index: " + (i - j));
                    // Use LPS fallback to continue matching efficiently
                    j = lps[j - 1];
                }
                // Case 2: Mismatch after some matches
                else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {

                    // If LPS provides a fallback, use it instead of resetting j to 0
                    if (j != 0) {
                        j = lps[j - 1];
                    } else {
                        // No fallback exists, simply move forward in the text
                        i++;
                    }
                }
            }
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // Read the main text from the user
            System.out.print("Enter the main text: ");
            String text = sc.nextLine();

            // Read the pattern to search for
            System.out.print("Enter the pattern: ");
            String pattern = sc.nextLine();

            // Perform KMP search
            kmpSearch(text, pattern);
        }
    }

