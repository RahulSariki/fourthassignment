package com.demo.fourthassignmentproblem3;
public class SavingsAccount extends Account {

    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double calculateInterest() {
        return balance * 0.04;
    }
}
