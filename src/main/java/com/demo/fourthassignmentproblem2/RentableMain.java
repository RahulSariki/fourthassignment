package com.demo.fourthassignmentproblem2;
public class RentableMain {
    public static void main(String[] args) {

        Car c = new Car("Honda City");
        c.displayDetails();
        c.calculateRent(3);  
        Bike b = new Bike("Yamaha");
        b.displayDetails();
        b.calculateRent(5);
    }
}
