package com.demo.fourthassignmentproblem2;
public class Bike implements Rentable {
    String brand;
    int dailyRate;
    Bike(String brand) {
        this.brand = brand;
        this.dailyRate = 400;
    }
    public int calculateRent(int days) {
    	double rent = days * dailyRate;
        System.out.println("Bike Brand: " + brand);
        System.out.println("Rent is " + dailyRate + " per day");
        System.out.println("Total Rent for " + days + " days: " + rent);
        return (int) rent;
    }
    public void displayDetails() {
        System.out.println("Bike available for rent");
    }
}
