package LW_02;
import java.util.*;

public class Q_05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        StringTokenizer tokenizer = new StringTokenizer(sentence);

        StringBuilder cleaned = new StringBuilder();

        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken();

            word = word.replaceAll("[^a-zA-Z0-9]", "");

            word = word.toLowerCase();

            cleaned.append(word);
        }

        String cleanedString = cleaned.toString();
        String reversed = new StringBuilder(cleanedString).reverse().toString();

        if (cleanedString.equals(reversed)) {
            System.out.println("The sentence IS a palindrome.");
        } else {
            System.out.println("The sentence is NOT a palindrome.");
        }
    }
}
