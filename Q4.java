import java.util.Scanner;
public class Q4 {

    // Method to check if it's safe to place a queen in the given row and column
    private static boolean isSafe(int[] board, int row, int col) {
        // Loop through all previous rows where queens have already been placed
        for (int i = 0; i < row; i++) {

            // If two queens are in the same column, it's not safe
            if (board[i] == col)
                return false;

            // Check the diagonals: if the difference in rows equals the difference in columns,
            // then queens are on the same diagonal
            if (Math.abs(board[i] - col) == Math.abs(i - row))
                return false;
        }
        return true; // It's safe to place a queen here
    }

    // Recursive method to solve the N-Queens problem
    private static boolean solve(int[] board, int row, int n) {

        // BASE CASE: If all queens are placed, return true (solution found)
        if (row == n)
            return true;

        // Try placing a queen in each column of the current row
        for (int col = 0; col < n; col++) {

            // Check if it's safe to place a queen in the current row and column
            if (isSafe(board, row, col)) {

                board[row] = col; // Place the queen in the current column of this row

                // Recursively try to place queens in the next row
                if (solve(board, row + 1, n))
                    return true; // If a solution is found, return true
            }
        }

        // If no valid position was found in this row, backtrack (try the next column)
        return false;
    }

    // Method to print the board with queens placed
    private static void printBoard(int[] board, int n) {
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {

                // If there is a queen in this position, print 'Q'
                if (board[row] == col)
                    System.out.print("Q ");
                else
                    System.out.print(". "); // If no queen, print a dot
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask the user to input the size of the board (N)
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        // Create a board array, where board[i] represents the column of the queen in row i
        int[] board = new int[n];

        // Start solving the N-Queens problem with a recursive backtracking approach
        if (solve(board, 0, n)) {
            System.out.println("One possible solution:");
            printBoard(board, n);  // Print the board with the solution
        } else {
            System.out.println("No solution exists.");
        }
    }
}
