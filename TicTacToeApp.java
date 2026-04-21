import java.util.Scanner;

public class TicTacToeInput {

    public static void main(String[] args) {
        // Calling the method and storing the returned value
        int selectedSlot = acceptUserSlot();
        
        System.out.println("Logic Control Returned: Player chose slot " + selectedSlot);
    }

    /**
     * UC3: Accept User Slot Input
     * Goal: Reads integer input from the player and returns it.
     */
    public static int acceptUserSlot() {
        Scanner sc = new Scanner(System.in);
        int slot;

        System.out.print("Enter a slot number (1-9): ");
        
        // Basic User Input Handling
        // Note: In a full game, you would add validation here to ensure 
        // the input is actually between 1-9 and is an integer.
        slot = sc.nextInt();

        // Return the slot value to the game logic
        return slot;
    }
}