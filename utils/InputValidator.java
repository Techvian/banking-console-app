package utils;

import java.util.Scanner;

/**
 * InputValidator — centralises all user input parsing and validation.
 * Prevents crashes from bad input across the entire application.
 */
public class InputValidator {

    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Reads a non-empty string from the user.
     */
    public String readNonEmptyString(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("  ⚠  Input cannot be empty. Please try again.");
        }
    }

    /**
     * Reads a positive double (e.g. for monetary amounts).
     */
    public double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(raw);
                if (value <= 0) {
                    System.out.println("  ⚠  Amount must be greater than zero.");
                } else {
                    return Math.round(value * 100.0) / 100.0;  // round to 2 decimal places
                }
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Invalid number: \"" + raw + "\". Please enter a numeric value.");
            }
        }
    }

    /**
     * Reads an integer within a given range (inclusive).
     */
    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  ⚠  Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Invalid input: \"" + raw + "\". Enter a whole number.");
            }
        }
    }

    /**
     * Reads a yes/no confirmation from the user.
     */
    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no"))  return false;
            System.out.println("  ⚠  Please enter 'y' or 'n'.");
        }
    }
}
