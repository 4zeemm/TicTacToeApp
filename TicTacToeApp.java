public class TicTacToeMapping {

    public static void main(String[] args) {
        // Example: Player chose slot 5
        int userSlot = 5;
        
        System.out.println("User entered slot: " + userSlot);
        convertToIndices(userSlot);
    }

    /**
     * UC4: Convert Slot Number to Board Index
     * Uses Division and Modulo for Mathematical Mapping.
     */
    public static void convertToIndices(int slot) {
        // Adjust for zero-based indexing (1-9 becomes 0-8)
        int adjustedSlot = slot - 1;

        // Calculate Row and Column
        int row = adjustedSlot / 3;
        int col = adjustedSlot % 3;

        // Display results
        System.out.println("Mapping Logic:");
        System.out.println("Row index: " + row);
        System.out.println("Column index: " + col);
        System.out.println("Board Position: board[" + row + "][" + col + "]");
    }
}