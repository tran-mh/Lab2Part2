import javax.swing.JOptionPane;

/**
 * This is Part 2 of Lab 2. It displays a commission 
 * amount given a number of shares and the 
 * price per share using JOptionPane.
 * @author Megan Tran
 * @since 2/22/2026
 * @version v1.0
 */
public class Chall15JOP 
{
    public static void main(String[] args) 
    {
       String inputString;                 // For reading input
       int sharesAmt;                      // Number of shares purchased
       double sharesPri;                   // Price per share
       final double commission = 0.03;     // Commission rate 3%
       double costShares;                  // Total cost of shares
       double costComm;                    // Commission cost
       double costTotal;                   // Total cost of everything
        
       // Get the number of shares purchased.
       inputString = 
           JOptionPane.showInputDialog("Enter number of shares purchased. ");
        
       // Convert the input into an int.
       sharesAmt = Integer.parseInt(inputString);
       
       // Get the price per share.
       inputString = 
           JOptionPane.showInputDialog("Enter price per share. ");
        
       // Convert the input to a double.
       sharesPri = Double.parseDouble(inputString);
       
       //Calculate.
       costShares = sharesAmt * sharesPri;
       costComm = costShares * commission;
       costTotal = costShares + costComm;
       
       // Display the resulting information. 
       System.out.println("Total cost of shares are: $" + costShares);
       System.out.println("Commission cost is: $" + costComm);
       System.out.println("Total cost is: $" + costTotal);
       
       // End the program.
       System.exit(0);
    }
}