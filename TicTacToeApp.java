import java.util.Random;

public class TicTacToeToss {
    // Game State Variables
    private static String player1Symbol;
    private static String player2Symbol;
    private static String currentPlayer;

    public static void main(String[] args) {
        performToss();
    }

    public static void performToss() {
        System.out.println("--- Game Started: Performing Random Toss ---");

        // 1. Random Number Generation
        Random random = new Random();
        int tossResult = random.nextInt(2); // Generates 0 or 1

        // 2. Conditional Logic based on Use Case
        if (tossResult == 0) {
            // Case 0: Player 1 starts
            currentPlayer = "Player 1";
            player1Symbol = "X";
            player2Symbol = "O";
        } else {
            // Case 1: Player 2 starts
            currentPlayer = "Player 2";
            player2Symbol = "X";
            player1Symbol = "O";
        }

        // 3. Store and Display Game State
        displayStartingState(tossResult);
    }

    private static void displayStartingState(int result) {
        System.out.println("Toss Result Value: " + result);
        System.out.println("First Player to Move: " + currentPlayer);
        System.out.println("Assignments: Player 1 is '" + player1Symbol + 
                           "', Player 2 is '" + player2Symbol + "'");
        System.out.println("-------------------------------------------");
    }
}