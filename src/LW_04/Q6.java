package LW_04;

public class Q6 {
    public static void main(String[] args) {
            int count = 0;

            for (int i = 10; i <= 49; i++) {
                System.out.print(i + " ");
                count++;

                if (count == 10) {   // After 10 numbers, start a new line
                    System.out.println();
                    count = 0;
                }
            }
        }
    }


