
package com.example.EmployeeManagementSystem;

import java.util.ArrayList;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: Rs. " + salary);
        System.out.println("----------------------------");
    }
}

public class App {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", "IT", 35000));
        employees.add(new Employee(102, "Priya", "HR", 30000));
        employees.add(new Employee(103, "Arun", "Finance", 40000));
        employees.add(new Employee(104, "Sneha", "Development", 45000));

        System.out.println("================================");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("================================");

        double totalSalary = 0;

        for (Employee employee : employees) {
            employee.displayDetails();
            totalSalary += employee.getSalary();
        }

        System.out.println("Total Employees: " + employees.size());
        System.out.println("Total Salary: Rs. " + totalSalary);
        System.out.println("Average Salary: Rs. "
                + (totalSalary / employees.size()));

        System.out.println("\nEmployee records displayed successfully!");
    }
}
