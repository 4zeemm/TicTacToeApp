public class TicTacToeValidation {

    // A 3x3 board representing the game state
    // '-' represents an empty cell
    private static char[][] board = {
        {'-', '-', '-'},
        {'-', 'X', '-'}, // Example: Center is already taken
        {'-', '-', '-'}
    };

    public static void main(String[] args) {
        // Test Case 1: Valid Move
        validateMove(0, 0); 

        // Test Case 2: Out of Bounds
        validateMove(3, 1); 

        // Test Case 3: Cell Already Taken
        validateMove(1, 1); 
    }

    /**
     * UC5: Validate User Move
     * Ensures indices are within 0-2 and the target cell is empty.
     */
    public static boolean validateMove(int row, int col) {
        System.out.println("Checking move at: [" + row + "][" + col + "]");

        // 1. Boundary Checking (0-2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Rejected: Move is out of bounds!");
            return false;
        }

        // 2. Conditional Logic: Check if cell is empty
        if (board[row][col] != '-') {
            System.out.println("Rejected: This cell is already occupied!");
            return false;
        }

        // If both checks pass
        System.out.println("Accepted: Move is valid.");
        return true;
    }
}