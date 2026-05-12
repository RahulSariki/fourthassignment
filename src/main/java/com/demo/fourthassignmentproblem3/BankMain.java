package com.demo.fourthassignmentproblem3;
public class BankMain {

	public static void main(String[] args) {
		SavingsAccount sa = new SavingsAccount("SA101", 10000);
        System.out.println("Savings Account Interest: " + sa.calculateInterest());

        CurrentAccount ca = new CurrentAccount("CA201", 10000);
        System.out.println("Current Account Interest: " + ca.calculateInterest());


	}

}
