/*2. 🔢 Number Guessing Game
Concepts used: Variables, conditionals, loops, input.

Generate a random number between 1 and 100.
Ask the user to guess the number.
Tell them if their guess is too high, too low, or correct.
Keep looping until they guess correctly.
*/
// This is the entry point of the program
public class Main {
    public static void main(String[] args) {
        // Create a new game object
        NumberGuessingGame game = new NumberGuessingGame();

        // Start the game
        game.play();
    }
}