package LW_04;
import java.util.Scanner;
public class Q5 {

        static String[] entrees = {"Tofu Burger", "Cajun Chicken", "Buffalo Wings", "Rainbow Fillet"};
        static double[] entreePrices = {3.49, 4.59, 3.99, 2.99};

        static String[] sides = {"Rice Cracker", "No-Salt Fries", "Zucchini", "Brown Rice"};
        static double[] sidePrices = {0.79, 0.69, 1.09, 0.59};

        static String[] drinks = {"Cafe Mocha", "Cafe Latte", "Espresso", "Oolong Tea"};
        static double[] drinkPrices = {1.99, 1.90, 2.49, 0.99};

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.println("Welcome to MyJava Lo-Fat Burgers!");

            displayMenu("Entree", entrees, entreePrices);
            int entreeChoice = getChoice(input, entrees.length);

            displayMenu("Side Dish", sides, sidePrices);
            int sideChoice = getChoice(input, sides.length);

            displayMenu("Drink", drinks, drinkPrices);
            int drinkChoice = getChoice(input, drinks.length);

            double total = entreePrices[entreeChoice] +
                    sidePrices[sideChoice] +
                    drinkPrices[drinkChoice];

            System.out.println("\n=== Your Order ===");
            System.out.println(entrees[entreeChoice] + " - $" + entreePrices[entreeChoice]);
            System.out.println(sides[sideChoice] + " - $" + sidePrices[sideChoice]);
            System.out.println(drinks[drinkChoice] + " - $" + drinkPrices[drinkChoice]);
            System.out.println("Total Price: $" + total);
        }

        public static void displayMenu(String title, String[] items, double[] prices) {
            System.out.println("\n=== " + title + " Menu ===");
            for (int i = 0; i < items.length; i++) {
                System.out.printf("%d. %-15s $%.2f%n", (i + 1), items[i], prices[i]);
            }
        }


        public static int getChoice(Scanner input, int max) {
            int choice;
            while (true) {
                System.out.print("Enter your choice (1-" + max + "): ");
                choice = input.nextInt();
                if (choice >= 1 && choice <= max) {
                    return choice - 1;   // convert to array index
                }
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
