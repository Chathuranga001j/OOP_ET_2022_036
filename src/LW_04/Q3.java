package LW_04;
import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        System.out.println("Enter a power of 10:");
        int power = scanner.nextInt();
            String name;
                switch (power) {
                    case 6:
                        name = "Million";
                        break;
                    case 9:
                        name = "Billion";
                        break;
                    case 12:
                        name = "Trillion";
                        break;
                    case 15:
                        name = "Quadrillion";
                        break;
                    case 18:
                        name = "Quintillion";
                        break;
                    case 21:
                        name = "Sextillion";
                        break;
                    case 30:
                        name = "Nonillion";
                        break;
                    case 100:
                        name = "Googol";
                        break;
                    default:
                        name = null;
                }

                if (name != null) {
                    System.out.println("10^" + power + " is " + name + ".");
                } else {
                    System.out.println("No corresponding word for the power " + power + ".");
                }
            }
        }


