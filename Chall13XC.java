import java.util.Scanner;

/**
 * This is extra credit of Lab 2. It displays a 
 * meal amount,its tax, tip, and the total meal 
 * cost including all using Scanner.
 * @author Megan Tran
 * @since 2/22/2026
 * @version v1.0
 */
public class Chall13XC 
{
    public static void main(String[] args) 
    {
       double mealPri;                    // Price of meal pretax and pretip
       final double taxRate = 0.0725;     // Tax 7.25%
       final double tipRate = 0.18;       // Tip 18%
       double tax;                        // Tax amount
       double tip;                        // Tip amount
       double mealTot;                    // Total including tax and tip
       
       // Create a Scanner object to read input.
       Scanner keyboard = new Scanner(System.in);
       
       // Get the price of meal before tax and tip is included.
       System.out.print("Enter meal amount: $");
       mealPri = keyboard.nextDouble();
       
       // Calculate.
       tax = mealPri * taxRate;
       tip = mealPri * tipRate;
       mealTot = mealPri + tax + tip;
       
       // Display the resulting information. 
       System.out.println("\nThe tax is: $" + tax);
       System.out.println("The tip is: $" + tip);
       System.out.println("The meal cost with tax and tip is: $" + mealTot);
    }
}
