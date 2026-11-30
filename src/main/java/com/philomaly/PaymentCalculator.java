package com.philomaly;
import java.util.Scanner;

public class PaymentCalculator {
    public static void main(String[] args) {
        double apr = 0;
        int numberOfPayments = 0;
        double loanAmount = 0;
        double downPayment = 0;
        double vehiclePrice = 0;
        double monthlyPayment;
        double creditScore = 0;
        int loanTerm = 0;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Vehicle Price: ");
        vehiclePrice = in.nextDouble();
        System.out.println("Enter Down Payment: ");
        downPayment = in.nextDouble();
        System.out.println("Loan Term (in number of years): ");
        loanTerm = in.nextInt();
        System.out.println("Please enter Annual Percentage Rate: ");
        apr = (in.nextDouble() / 100);
        numberOfPayments = loanTerm * 12;
        double monthlyInterestRate = apr / 12;
        loanAmount = vehiclePrice - downPayment;
        monthlyPayment = (loanAmount) * monthlyInterestRate * ((Math.pow((1 + monthlyInterestRate), numberOfPayments)) / (Math.pow((1 + monthlyInterestRate),(numberOfPayments)) - 1));
        System.out.printf("Monthly Payment: %.2f%n", monthlyPayment);
    }
}
