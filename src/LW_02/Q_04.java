package LW_02;
import java.util.*;

public class Q_04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        Arrays.sort(numbers);
        int secondLargest = numbers[3];

        System.out.println("The second largest number is: " + secondLargest);
    }
}
