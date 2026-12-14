
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(100) + 1;

        int guess;
        int attempts = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess the number!");

        do {
            System.out.print("\nEnter your guess: ");
            guess = sc.nextInt();

            attempts++;

            if (guess > number) {
                System.out.println("Too High! Try again.");
            }
            else if (guess < number) {
                System.out.println("Too Low! Try again.");
            }
            else {
                System.out.println("Congratulations! You guessed it correctly.");
                System.out.println("The correct number was: " + number);
                System.out.println("Total attempts: " + attempts);
            }

        } while (guess != number);

        sc.close();
    }
}
