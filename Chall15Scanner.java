import java.util.Scanner;

/**
 * This is Part 2 of Lab 2. It displays a commission 
 * amount given a number of shares and the 
 * price per share using Scanner.
 * @author Megan Tran
 * @since 2/22/2026
 * @version v1.0
 */
public class Chall15Scanner 
{
    public static void main(String[] args) 
    {
       int sharesAmt;                      // Number of shares purchased
       double sharesPri;                   // Price per share
       final double commission = 0.03;     // Commission rate 3%
       double costShares;                  // Total cost of shares
       double costComm;                    // Commission cost
       double costTotal;                   // Total cost of everything
       
       // Create a Scanner object to read input.
       Scanner keyboard = new Scanner(System.in);
       
       // Get the number of shares purchased.
       System.out.print("Enter number of shares purchased: ");
       sharesAmt = keyboard.nextInt();
        
       // Get the price per share.
       System.out.print("Enter price per share: $");
       sharesPri = keyboard.nextDouble();
       
       //Calculate.
       costShares = sharesAmt * sharesPri;
       costComm = costShares * commission;
       costTotal = costShares + costComm;
       
       // Display the resulting information. 
       System.out.println("\nTotal cost of shares are: $" + costShares);
       System.out.println("Commission cost is: $" + costComm);
       System.out.println("Total cost is: $" + costTotal);
    }
}
