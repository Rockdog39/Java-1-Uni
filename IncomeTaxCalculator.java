import java.util.InputMismatchException;
import java.util.Scanner;

/* Program to calculate the income tax payable based off based off filing status and taxable income for 
 * the financial year
 */

public class IncomeTaxCalculator {
    public static void main(String[] args) {
        // Store Tax rates as named constants for easy updating should rates change
        final double TAX_A = .10;
        final double TAX_B = .15;
        final double TAX_C = .25;
        final double TAX_D = .28;
        final double TAX_E = .33;
        final double TAX_F = .35;
        Scanner input = new Scanner (System.in);
        boolean continueInput = false;// initialise value
        int filingStatus = -1;  // default invalid value
        
        //loop to get user choice of filing status and validate the input
        while (!continueInput) {
            System.out.println("Enter the filing status (0 = Single, 1 = Married Filing Jointly or Qualified Widow(er), ");
            System.out.print("2 = Married Filing Separately, or 3 = Head of Household): ");
            try {
                filingStatus = input.nextInt();
                if (filingStatus >= 0 && filingStatus <= 3) {
                continueInput = true;
                } else {
                    System.out.println("\nInvalid input. Choice must be 0, 1, 2, or 3.\n");
                }
            }
            catch (InputMismatchException ex) {
                System.out.println("\nInvalid input, please try again.\n");
                input.next();
            }    
        }
        
        //loop to get users input of income and validate input
        double income = -1; // default invalid value
        continueInput = false;
        while (!continueInput) {  
            System.out.print("\nEnter the taxable income: ");  
            try {                
                income = input.nextDouble();
                if (income >= 0) {
                    continueInput = true;
                }   else {
                    System.out.println("\nInvalid input, please enter an amount >= 0");                         
                }
            }
            catch (InputMismatchException ex) {
                System.out.println("\nInvalid input, please enter a valid amount");
                input.nextLine();
            }
        }
        input.close();

        // switch statement to calculate tax based off filing status
        double tax = 0;
        switch (filingStatus) {
            case 0: {
            double thresholdA = 8350;
            double thresholdB = 33950;
            double thresholdC = 82250;
            double thresholdD = 171550;
            double thresholdE = 372950;
            tax = calculateTax(income, thresholdA, thresholdB, thresholdC, thresholdD, thresholdE, TAX_A, TAX_B, TAX_C, TAX_D, TAX_E, TAX_F);
            break;
        }
            case 1: {
            double thresholdA = 16700;
            double thresholdB = 67900;
            double thresholdC = 137050;
            double thresholdD = 208850;
            double thresholdE = 372950;
            tax = calculateTax(income, thresholdA, thresholdB, thresholdC, thresholdD, thresholdE, TAX_A, TAX_B, TAX_C, TAX_D, TAX_E, TAX_F);
            break;
        }         
        case 2: {
            double thresholdA = 8350;
            double thresholdB = 33950;
            double thresholdC = 68525;
            double thresholdD = 104425;
            double thresholdE = 186475;
            tax = calculateTax(income, thresholdA, thresholdB, thresholdC, thresholdD, thresholdE, TAX_A, TAX_B, TAX_C, TAX_D, TAX_E, TAX_F);
            break;
        }       
        case 3: {
            double thresholdA = 11950;
            double thresholdB = 45500;
            double thresholdC = 117450;
            double thresholdD = 190200;
            double thresholdE = 372950;
            tax = calculateTax(income, thresholdA, thresholdB, thresholdC, thresholdD, thresholdE, TAX_A, TAX_B, TAX_C, TAX_D, TAX_E, TAX_F);
            break;
        }     

        }
    System.out.printf("\nTax is: $%,.2f\n", tax);    // output total tax
    }   

    //method to calculate tax to be used in each switch case based off the different thresholds
    public static double calculateTax(double income, double a, double b, double c, double d, double e,
    double rateA, double rateB, double rateC, double rateD, double rateE, double rateF) {
        double tax = 0;

        if (income > e) {
            tax = (income - e) * rateF + (e - d) * rateE + (d - c) * rateD + (c - b) * rateC + (b - a) * rateB + a * rateA;
        } else if (income > d) {
            tax = (income - d) * rateE + (d - c) * rateD + (c - b) * rateC + (b - a) * rateB + a * rateA;
        } else if (income > c) {
            tax = (income - c) * rateD + (c - b) * rateC + (b - a) * rateB + a * rateA;
        } else if (income > b) {
            tax = (income - b) * rateC + (b - a) * rateB + a * rateA;
        } else if (income > a) {
            tax = (income - a) * rateB + a * rateA;
        } else {
            tax = income * rateA;
        }
        return tax;
    }
}                 

