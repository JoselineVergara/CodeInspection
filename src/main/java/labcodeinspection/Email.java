package labcodeinspection;

import java.util.Locale;
import java.security.SecureRandom;

/**
 * Represents an employee email account with automatic email generation
 * and password creation functionality.
 * This class handles the creation of company email addresses based on
 * employee names and department assignments.
 */
public class Email {

    /** Employee's first name */
    private final String firstName;
    
    /** Employee's last name */
    private final String lastName;
    
    /** Randomly generated password for the email account */
    private String password;
    
    /** Department code assigned to the employee */
    private String department;
    
    /** Default length for generated passwords */
    private static final int DEFAULT_PWD_LENGTH = 8;
    
    /** Complete email address for the employee */
    private String emailAddress;
    
    /** Company domain suffix for all email addresses */
    private static final String COMPANY_DOMAIN = "espol.edu.ec";
    
    /** Secure random number generator for password creation */
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    /**
     * Constructs a new Email object for an employee.
     * 
     * @param firstName the employee's first name
     * @param lastName the employee's last name
     */
    public Email(final String firstName, final String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Displays the employee's email account information to the console.
     * Shows first name, last name, department, email address, and password.
     */
    public void showInfo() {
        System.out.println("\nFIRST NAME= " + firstName + "\nLAST NAME= " + lastName);
        System.out.println("DEPARTMENT= " + department + "\nEMAIL= " + emailAddress + "\nPASSWORD= " + password);
    }

    /**
     * Sets the employee's department based on a numeric choice.
     * 
     * @param depChoice the department code (1=sales, 2=dev, 3=acct)
     */
    public void setDepartment(final int depChoice) {
        switch (depChoice) {
            case 1:
                this.department = "sales";
                break;
            case 2:
                this.department = "dev";
                break;
            case 3:
                this.department = "acct";
                break;
            default:
                this.department = "unknown";
                break;
        }
    }

    /**
     * Generates a random password of specified length.
     * Uses a combination of lowercase, uppercase letters, digits, and special characters.
     * 
     * @param length the desired length of the password
     * @return a randomly generated password string
     */
    private String randomPassword(final int length) {
        final String characterSet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890#$&@*";
        final char[] passwordChars = new char[length];
        
        for (int i = 0; i < length; i++) {
            final int randomIndex = SECURE_RANDOM.nextInt(characterSet.length());
            passwordChars[i] = characterSet.charAt(randomIndex);
        }
        
        return new String(passwordChars);
    }

    /**
     * Generates the complete email address and password for the employee.
     * The email format is: firstname.lastname@department.espol.edu.ec
     * Also creates a random password of default length.
     */
    public void generateEmail() {
        this.password = this.randomPassword(DEFAULT_PWD_LENGTH);
        this.emailAddress = this.firstName.toLowerCase(Locale.getDefault()) + "." +
                           this.lastName.toLowerCase(Locale.getDefault()) +
                           "@" + this.department + "." + COMPANY_DOMAIN;
    }
    
    /**
     * Gets the generated email address.
     * 
     * @return the employee's email address
     */
    public String getEmailAddress() {
        return emailAddress;
    }
    
    /**
     * Gets the generated password.
     * 
     * @return the employee's password
     */
    public String getPassword() {
        return password;
    }
    
    /**
     * Gets the employee's department.
     * 
     * @return the department code
     */
    public String getDepartment() {
        return department;
    }
    
    /**
     * Gets the employee's first name.
     * 
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }
    
    /**
     * Gets the employee's last name.
     * 
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }
}