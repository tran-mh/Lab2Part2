import java.util.Scanner;

/**
 * The is Part 2 of Lab 2. It prints out "San
 * Diego" in upper and lower case.
 * @author Megan Tran
 * @since 2/21/2026
 * @version v1.0
 */
public class Chall12 
{
    public static void main(String[] args) 
    {
        String city;        // To hold city name
        int strSize;        // Chars in city name
        char firstLtr;      // First letter in city name
        
        // Create a Scanner object to read input.
        Scanner keyboard = new Scanner(System.in);
        
        // Enter the name of the city.
        System.out.print("Enter a city: ");
        city = keyboard.nextLine();
        
        // Get the number of characters in city name.
        strSize = city.length();
        
        // Get the first letter of the city.
        firstLtr = city.charAt(0);
        
        // Display the resulting information.
        System.out.println("\nThe city entered has: " + strSize + " chars");
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("First character: " + firstLtr);
    }
}