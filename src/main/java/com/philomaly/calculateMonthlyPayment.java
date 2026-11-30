package com.philomaly;

public class calculateMonthlyPayment {
    
    int numberOfPayments = 0;
    double loanAmount = 0;
    double monthlyPayment;
    double creditScore = 0;

    public double calcMonthly(double vehiclePrice, double downPayment,
        int loanTerm, double apr) {
        apr = (apr / 100);
        numberOfPayments = loanTerm * 12;
        double monthlyInterestRate = apr / 12;
        loanAmount = vehiclePrice - downPayment;
        monthlyPayment = (loanAmount) * monthlyInterestRate * 
        ((Math.pow((1 + monthlyInterestRate), numberOfPayments)) / 
            (Math.pow((1 + monthlyInterestRate),(numberOfPayments)) - 1));
        return monthlyPayment;
        }// end calcMonthly() method

}
