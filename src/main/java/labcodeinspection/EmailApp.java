package labcodeinspection;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Main application class for creating employee email accounts.
 * This utility class provides a console interface for generating
 * email addresses based on employee information and department selection.
 */
public final class EmailApp {

    /**
     * Menu text displaying department code options for user selection.
     */
    private static final String DEPARTMENT_MENU = 
        "\nDEPARTMENT CODE\n1. for sales\n2. for Development\n3. for accounting\nEnter code: ";
    
    /**
     * Private constructor to prevent instantiation of utility class.
     * @throws UnsupportedOperationException always, as this is a utility class
     */
    private EmailApp() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Main entry point for the email application.
     * Prompts user for employee information and generates an email account.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(final String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            final String firstName = promptInput(scanner, "Enter your first name: ");
            final String lastName = promptInput(scanner, "Enter your last name: ");

            final int depChoice = promptDepartment(scanner);

            final Email email = new Email(firstName, lastName);
            email.setDepartment(depChoice);
            email.generateEmail();
            email.showInfo();

        } catch (final InputMismatchException e) {
            System.err.println("Invalid input. Please enter a valid number for department.");
        } catch (final IllegalArgumentException e) {
            System.err.println("Invalid argument: " + e.getMessage());
        } catch (final RuntimeException e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Prompts the user for text input and validates that it's not empty.
     * Continues prompting until valid input is received.
     * 
     * @param scanner the Scanner object for reading user input
     * @param prompt the message to display to the user
     * @return the validated non-empty user input
     */
    private static String promptInput(final Scanner scanner, final String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        while (input.isEmpty()) {
            System.out.print("Input cannot be empty. " + prompt);
            input = scanner.nextLine().trim();
        }

        return input;
    }

    /**
     * Prompts the user to select a department code.
     * Validates that the selection is within the valid range (1-3).
     * 
     * @param scanner the Scanner object for reading user input
     * @return the validated department code (1, 2, or 3)
     */
    private static int promptDepartment(final Scanner scanner) {
        System.out.print(DEPARTMENT_MENU);
        int choice = scanner.nextInt();

        while (choice < 1 || choice > 3) {
            System.out.print("Invalid choice. Please enter 1, 2, or 3: ");
            choice = scanner.nextInt();
        }

        return choice;
    }
}