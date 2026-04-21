public class TicTacToe {
    
    // 2D Array to represent the board
    private char[][] board;
    private static final int BOARD_SIZE = 3;
    private static final char EMPTY_CELL = '-';
    
    // Constructor to initialize the board
    public TicTacToe() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    // Initialize all cells with empty symbol
    private void initializeBoard() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                board[row][col] = EMPTY_CELL;
            }
        }
    }
    
    // Print the board in a readable format
    private void displayBoard() {
        System.out.println("=== Tic-Tac-Toe Board ===\n");
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                System.out.print(board[row][col]);
                if (col < BOARD_SIZE - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
    
    // Main method - entry point of the program
    public static void main(String[] args) {
        // Create and initialize the board
        TicTacToe game = new TicTacToe();
        
        // Display the empty board
        game.displayBoard();
        
        System.out.println("Game board is ready! Let's play Tic-Tac-Toe!");
    }
}