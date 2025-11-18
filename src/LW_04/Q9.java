package LW_04;
import java.util.Scanner;
public class Q9 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter number of rows: ");
            int rows = input.nextInt();

            for (int i = 1; i <= rows; i++) {

                for (int s = 1; s <= rows - i; s++) {
                    System.out.print(" ");
                }

                for (int star = 1; star <= (2 * i - 1); star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }


