import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    private int secretNumber; // not final anymore (because we’ll reset it)
    private final Random random = new Random();

    // Method to generate a new random number
    private void resetSecretNumber() {
        secretNumber = random.nextInt(100) + 1;
    }

    // Method to start and run the game
    public void play() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🎲 Welcome to the Number Guessing Game!");

        boolean playAgain = true;

        while (playAgain) {
            resetSecretNumber();
            System.out.println("I have picked a number between 1 and 100. Can you guess it?");

            // Guessing loop
            while (true) {
                System.out.print("Enter your guess (1-100): ");

                if (!scanner.hasNextInt()) {
                    System.out.println("⚠️ Invalid input! Please enter a number between 1 and 100.");
                    scanner.next();
                    continue;
                }

                int guess = scanner.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("⚠️ Out of range! Please enter a number between 1 and 100.");
                    continue;
                }

                if (guess < secretNumber) {
                    System.out.println("Too low! Try again.");
                } else if (guess > secretNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("🎉 Congratulations! You guessed it right. The number was " + secretNumber + ".");
                    break;
                }
            }

            // Ask if the player wants to play again
            System.out.print("Do you want to play again? (Y/N): ");
            String response = scanner.next().trim().toUpperCase();
            playAgain = response.equals("Y");
        }

        System.out.println("👋 Goodbye, thanks for playing! Game designed by Sajid Hussain.");
        scanner.close();
    }
}