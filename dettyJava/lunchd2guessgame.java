import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secretNumber = 16;
        int guess = 0;
        int attempts = 0;

        System.out.println("===== GUESSING GAME =====");
        System.out.println("Guess the secret number:");

        while (guess != secretNumber) {

            System.out.print("Enter your guess: ");
            guess = input.nextInt();

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.");

            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.");

            } else {
                System.out.println("Congratulations! You guessed correctly.");
                System.out.println("Secret number: " + secretNumber);
                System.out.println("Total attempts: " + attempts);
            }
        }

    }
}
