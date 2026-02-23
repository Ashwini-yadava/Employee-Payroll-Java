package com.gqt.payroll;

import java.io.Serializable;

public class Employee implements Serializable {
    private int id;
    private String name;
    private double basicSalary;

    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getId() {
        return id;
    }

    public double calculateSalary() {
        double hra = basicSalary * 0.2;
        double da = basicSalary * 0.1;
        return basicSalary + hra + da;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Final Salary: " + calculateSalary());
        System.out.println("---------------------------");
    }
}