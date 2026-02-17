package ecommerce.util;

import java.util.Scanner;

/**
 * Utility class for console input operations
 * Demonstrates helper/utility pattern
 */
public class ConsoleHelper {
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Reads a line of text from console
     */
    public static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads an integer from console
     */
    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    /**
     * Reads a double from console
     */
    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    /**
     * Reads a yes/no confirmation
     */
    public static boolean readConfirmation(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("Please enter 'y' or 'n'");
            }
        }
    }

    /**
     * Pauses execution until user presses enter
     */
    public static void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Clears console (simulated)
     */
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    /**
     * Prints a header
     */
    public static void printHeader(String title) {
        int width = 80;
        System.out.println("\n" + "=".repeat(width));
        int padding = (width - title.length()) / 2;
        System.out.println(" ".repeat(padding) + title);
        System.out.println("=".repeat(width) + "\n");
    }

    /**
     * Prints a separator line
     */
    public static void printSeparator() {
        System.out.println("-".repeat(80));
    }
}
