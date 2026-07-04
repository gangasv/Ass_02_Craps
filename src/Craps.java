import java.util.Random;
import java.util.Scanner;

public class Craps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        boolean playAgain = true;

        System.out.println("=== Welcome to the Craps Game ===");

        while (playAgain) {
            System.out.println("\n--- New Round Started ---");

            // Phase 1: The Come-out roll
            int die1 = rnd.nextInt(6) + 1; // Linear generation 1 to 6
            int die2 = rnd.nextInt(6) + 1; // Linear generation 1 to 6
            int sum = die1 + die2;         // Combined Gaussian distribution 2 to 12

            System.out.printf("Initial Roll: Die 1 = %d, Die 2 = %d | Sum = %d\n", die1, die2, sum);

            // Evaluate the Come-out roll conditions
            if (sum == 7 || sum == 11) {
                // Case i: Natural (Win)
                System.out.println("Result: You won with a natural!");
            } else if (sum == 2 || sum == 3 || sum == 12) {
                // Case ii: Crapped out (Loss)
                System.out.println("Result: Crapped out! You lose.");
            } else {
                // Case iii: Establish Point
                int point = sum;
                System.out.printf("Result: The sum %d is now the point.\n", point);

                // Phase 2: Rolling against the point (Indefinite while loop)
                boolean pointPhase = true;
                while (pointPhase) {
                    System.out.print("Trying for point... Press Enter to roll again.");
                    in.nextLine(); // Interactively pauses the execution for the player

                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.printf("Subsequent Roll: Die 1 = %d, Die 2 = %d | Sum = %d\n", die1, die2, sum);

                    if (sum == point) {
                        System.out.println("Status: Made point and won!");
                        pointPhase = false; // Ends point phase loop
                    } else if (sum == 7) {
                        System.out.println("Status: Got a seven and lost.");
                        pointPhase = false; // Ends point phase loop
                    } else {
                        System.out.println("Status: Trying for point");
                    }
                }
            }

            // Prompt the user to play again with a validation loop
            boolean validPrompt = false;
            while (!validPrompt) {
                System.out.print("\nDo you want to play again? (Y/N): ");
                String input = in.nextLine().trim();
                if (input.equalsIgnoreCase("Y")) {
                    playAgain = true;
                    validPrompt = true;
                } else if (input.equalsIgnoreCase("N")) {
                    playAgain = false;
                    validPrompt = true;
                    System.out.println("\nThank you for playing Craps! Goodbye.");
                } else {
                    System.out.println("Invalid input. Please enter Y or N.");
                }
            }
        }
        in.close();
    }
}