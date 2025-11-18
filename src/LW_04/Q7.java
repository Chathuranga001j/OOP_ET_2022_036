package LW_04;
import java.util.Scanner;
public class Q7 {
    public static int countDigits(int num) {
            num = Math.abs(num);   // Handle negative numbers just in case
            if (num == 0) return 1;

            int count = 0;
            while (num > 0) {
                num /= 10;
                count++;
            }
            return count;
        }

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            while (true) {
                System.out.print("Enter an integer (negative to stop): ");
                int value = input.nextInt();

                if (value < 0) {
                    System.out.println("Program ended.");
                    break;
                }

                System.out.println("Number of digits: " + countDigits(value));
                System.out.println();
            }
        }
    }


