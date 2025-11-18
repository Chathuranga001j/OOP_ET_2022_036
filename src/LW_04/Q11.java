package LW_04;
import java.util.Random;
import java.util.Scanner;
public class Q11 {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random rand = new Random();

            int numberToGuess = rand.nextInt(100) + 1; // Random number from 1 to 100
            int userGuess = 0;

            System.out.println("I have chosen a number between 1 and 100.");
            System.out.println("Try to guess it!");

            while (userGuess != numberToGuess) {
                System.out.print("Enter your guess: ");
                userGuess = scanner.nextInt();

                if (userGuess > numberToGuess) {
                    System.out.println("Too high! Try again.");
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Correct! You guessed the number!");
                }
            }

            scanner.close();
        }
    }


