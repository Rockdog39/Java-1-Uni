import java.util.Scanner;

/* Program to calculate the total Zoo entry cost per group, and total takings
* for multiple groups. Control is given to user to choose to continue entering
* groups by inputting 1.
*/
public class ZooTickets {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Store ticket prices as named constant (Avoiding magic numbers) to enable easy update if ticket prices change
        final int PRICE_ACCOMPANIED_CHILD = 2;
        final int PRICE_CHILD = 5;
        final int PRICE_ADULT = 10;
        final int PRICE_SENIOR = 8;

        int totalTakings = 0; // initialise value for accumulator        
        
        int continueInput; // initialise variable for input in do while loop

        // loop while ever user enters 1, or quit if user enters 0
        do {
            //Get users input to enter a group or not
            continueInput = getValidChoice(input, "\nEnter a group? (Yes=1/No=0): ");
            if (continueInput == 1) {
                int children = getValidChoice(input, "Enter the number of children (age 6-15): ");
                int adults = getValidChoice(input, "Enter the number of adults (age 16-59): ");
                int seniors = getValidChoice(input, "Enter the number of seniors (age 60+): ");
            // calculate number of accompanied/unaccompanied children
                int accompaniedChildren = 0;
                int totalChaperon = adults + seniors;
                while (totalChaperon > 0 && children > 0) {
                    accompaniedChildren++;
                    children--;
                    totalChaperon--;
                }
        
            // Calculate the total entry charge for each group
                int entryCharge = (accompaniedChildren * PRICE_ACCOMPANIED_CHILD) + (children * PRICE_CHILD) + (adults * PRICE_ADULT) + (seniors * PRICE_SENIOR);
            // Increase accumulator for total takings for multiple groups
                totalTakings += entryCharge;

                System.out.println("Total Entry Charge is $" + entryCharge);
            }   else if (continueInput == 0) {
                    break;            
            }   else {
                System.out.print("Invalid input, please enter 1 for Yes or 0 for No: ");
            }

        } while (continueInput == 1 || continueInput == 0);

    // Output total takings if user quits entering groups
    System.out.println("Total takings: $" + totalTakings);
    input.close();    
    } 
    
    // method to validate users choice during inputs, ensuring a positive integer (or zero) is entered.
    public static int getValidChoice(Scanner input, String prompt)  {
        int choice;        
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                choice = input.nextInt();
                if (choice >= 0) {
                    return choice;
                } else {
                    System.out.println("Please enter a number greater than or equal to 0.");
                }   
            } else {
                System.out.print("Invalid input, please enter a number.\n");
                input.next();
                }           
        }                 
    }
        
}