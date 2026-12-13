import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int low_limit = 1;
        int high_limit = 100;
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int secretNum = r.nextInt(high_limit - low_limit + 1) + low_limit;
        System.out.print("Enter a number between " + low_limit + " and " + high_limit + ": ");
        int user_input = sc.nextInt();
        int attempt_counter = 0;
        final int MAX_ATTEMPTS = 6;
        while (attempt_counter != MAX_ATTEMPTS) {
            attempt_counter++;
            if (user_input == secretNum) {
                System.out.println("You guessed the number!");
                System.out.println("Number of attempts: " + attempt_counter);
                break;
            }
            else if (user_input < secretNum) {
                if (user_input < low_limit || user_input > high_limit) {
                    System.out.println("Please enter a number within the specified range.");
                    attempt_counter--;
                }
                else {
                    System.out.println("Too Low!");
                    low_limit = user_input+1;
                }
            }
            else if (user_input > secretNum) {
                if (user_input < low_limit || user_input > high_limit) {
                    System.out.println("Please enter a number within the specified range.");
                    attempt_counter--;
                }
                else {
                    System.out.println("Too High!");
                    high_limit = user_input-1;
                }
            }
            if (attempt_counter != MAX_ATTEMPTS) {
                System.out.print("Enter a number between " + low_limit + " and " + high_limit + ": ");
                user_input = sc.nextInt();
            }
        }
        sc.close();
        if (attempt_counter == MAX_ATTEMPTS && user_input != secretNum) {
            System.out.println("You lost the game! The secret number was: " + secretNum);
        }
    }
}