package com.demo.fourthassignmentproblem3;
public class CurrentAccount extends Account {

    CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double calculateInterest() {
        return 0.0;
    }
}