
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char choice;

        do {
            int number = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;
            int maxAttempts = 7;

            System.out.println("\nWelcome to Number Guessing Game!");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have 7 attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > number) {
                    System.out.println("Too high! Try again.");
                } else if (guess < number) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Congratulations! You guessed correctly.");
                    System.out.println("Total attempts: " + attempts);
                    break;
                }
            }

            if (attempts == maxAttempts && guess != number) {
                System.out.println("Game Over!");
                System.out.println("Correct number was: " + number);
            }

            System.out.print("Do you want to play again? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Thank you for playing!");

        sc.close();
    }
}
