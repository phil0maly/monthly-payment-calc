package com.philomaly;

public class calculateMonthlyPayment {
    
    double creditScore = 0;
    double apr = 0;
    public double calcMonthly(double vehiclePrice, double downPayment,
        int loanTerm, double apr) {
        apr = (apr / 100);
        int numberOfPayments = loanTerm * 12;
        if(apr == 0.0) {
            return (vehiclePrice - downPayment) / numberOfPayments;
        } else {
            double monthlyInterestRate = apr / 12;
            double loanAmount = vehiclePrice - downPayment;
            double monthlyPayment = (loanAmount) * monthlyInterestRate * 
            ((Math.pow((1 + monthlyInterestRate), numberOfPayments)) / 
                (Math.pow((1 + monthlyInterestRate),(numberOfPayments)) - 1));
            return monthlyPayment;
        }// end if-else statements
        }// end calcMonthly() method

    //=====================================================================================

    public double determineAPR(double creditScore) {
        // add formula here
        return apr;
    }

}
