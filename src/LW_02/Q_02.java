package LW_02;
import java.util.*;

public class Q_02 {
    public static void main(String[] args) {
        int number;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        number = scanner.nextInt();
        int count = 0;
        for (int i = 0; number > 0; count++) {
                number = number / 10;
            }
            System.out.println("Number of digits in your number is: " + count);
        }
    }




