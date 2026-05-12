package com.demo.fourthassignmentproblem2;
public class Car implements Rentable {
    String brand;
    int dailyRate;
    Car(String brand) {
        this.brand = brand;
        this.dailyRate = 1000;
    }
    public int calculateRent(int days) {
        double rent = days * dailyRate;
        System.out.println("Car Brand: " + brand);
        System.out.println("Rent per day: " + dailyRate);
        System.out.println("Total Rent for " + days + " days: " + rent);
        return (int) rent;
    }
    public void displayDetails() {
        System.out.println("Car available for rent");
    }
}