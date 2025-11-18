package LW_04;
import java.util.Scanner;
public class Q12 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a sentence: ");
            String sentence = scanner.nextLine();

            System.out.print("Enter the word to replace: ");
            String target = scanner.nextLine();

            System.out.print("Enter the replacement word: ");
            String replacement = scanner.nextLine();

            String modifiedSentence = sentence.replaceAll("\\b" + target + "\\b", replacement);

            System.out.println("Modified sentence: " + modifiedSentence);

            scanner.close();
        }
    }


