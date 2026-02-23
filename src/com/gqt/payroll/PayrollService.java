package com.gqt.payroll;

import java.io.*;
import java.util.ArrayList;

public class PayrollService {

    private ArrayList<Employee> employees = new ArrayList<>();
    private final String FILE_NAME = "employees.dat";

    public void addEmployee(Employee emp) {
        employees.add(emp);
        saveToFile();
        System.out.println("Employee Added Successfully!");
    }

    public void viewEmployees() {
        loadFromFile();
        if (employees.isEmpty()) {
            System.out.println("No Employees Found!");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    public void searchEmployee(int id) {
        loadFromFile();
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.display();
                return;
            }
        }
        System.out.println("Employee Not Found!");
    }

    public void deleteEmployee(int id) {
        loadFromFile();
        employees.removeIf(e -> e.getId() == id);
        saveToFile();
        System.out.println("Employee Deleted!");
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            employees = (ArrayList<Employee>) ois.readObject();
        } catch (Exception e) {
            // ignore if file not found
        }
    }
}