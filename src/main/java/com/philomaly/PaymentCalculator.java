package com.philomaly;
import java.util.Scanner;

public class PaymentCalculator {
    public static void main(String[] args) {
        calculateMonthlyPayment monthly = new calculateMonthlyPayment();
        double apr = 0;
        double downPayment = 0;
        double vehiclePrice = 0;
        int loanTerm = 0;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Vehicle Price: ");
        vehiclePrice = in.nextDouble();
        System.out.println("Enter Down Payment: ");
        downPayment = in.nextDouble();
        System.out.println("Loan Term (in number of years): ");
        loanTerm = in.nextInt();
        System.out.println("Please enter Annual Percentage Rate: ");
        apr = in.nextDouble();
        double monthlyPayment = monthly.calcMonthly(vehiclePrice, downPayment, loanTerm, apr);
        System.out.printf("Monthly Payment: %.2f%n", monthlyPayment);
    }
}
