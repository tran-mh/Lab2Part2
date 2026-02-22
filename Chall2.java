import java.util.Scanner;

/**
 * The is Part 2 of Lab 2. It prints out my first,
 * middle, and last name, as well as my initals.
 * @author Megan Tran
 * @since 2/21/2026
 * @version v1.0
 */
public class Chall2 
{
    public static void main(String[] args) 
    {
        // Create a Scanner object to read input.
        Scanner keyboard = new Scanner(System.in);
        
        // Get the user's first name.
        System.out.print("Enter your first name: ");
        String firstName = keyboard.nextLine();
        
        // Get the user's middle name.
        System.out.print("Enter your middle name: ");
        String middleName = keyboard.nextLine();
        
        // Get the user's last name.
        System.out.print("Enter your last name: ");
        String lastName = keyboard.nextLine();
        
        // Get the first letter of each name.
        char firstInit = firstName.charAt(0);
        char middleInit = middleName.charAt(0);
        char lastInit = lastName.charAt(0);
        
        // Display the resulting information.
        System.out.println("\nMy name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInit + middleInit + lastInit);
    }
}