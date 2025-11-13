package LW_01;

import java.util.Scanner;

public class Q_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an odd-length word: ");
        String word = input.nextLine();

        int length = word.length();

        if (length % 2 == 0) {
            System.out.println("Please enter a word with an odd number of characters.");
        } else {
            int middleIndex = length / 2; // middle character index
            char middleChar = word.charAt(middleIndex);
            System.out.println("The middle character is: " + middleChar);
        }

        input.close();
    }
}
