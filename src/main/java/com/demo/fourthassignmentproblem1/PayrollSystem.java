package com.demo.fourthassignmentproblem1;

import java.util.Scanner;

public class PayrollSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Employee emp;
		System.out.print("Enter Manager Name: ");
        String mName = sc.nextLine();
        System.out.print("Enter Manager Salary: ");
        double mSalary = sc.nextDouble();
        sc.nextLine();
        emp = new Manager(mName, mSalary);
        emp.displayDetails();
        System.out.println("Bonus :" + emp.calculateBonus());
        System.out.println();

        System.out.print("Enter Developer Name: ");
        String dName = sc.nextLine();
        sc.nextLine();
        System.out.print("Enter Developer Salary: ");
        double dSalary = sc.nextDouble();
        emp = new Developer(dName, dSalary);
        emp.displayDetails();
        System.out.println("Bonus :" + emp.calculateBonus());
    }
}
class Employee {
    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    double calculateBonus() {
        return salary * 0.05;
    }
    void displayDetails() {
        System.out.println("Name   : " + name);
        System.out.println("Salary : ₹" + salary);
    }
}
class Manager extends Employee {
    Manager(String name, double salary) {
        super(name, salary);
    }
    double calculateBonus() {
        return salary * 0.10;
    }
}
class Developer extends Employee {
    Developer(String name, double salary) {
        super(name, salary);
    }
    double calculateBonus() {
        return salary * 0.07;
    }
    }


