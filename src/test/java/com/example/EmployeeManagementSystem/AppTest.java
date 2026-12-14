
package com.example.EmployeeManagementSystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testEmployeeManagementSystem() {
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }

    @Test
    void testEmployeeCreation() {
        Employee employee = new Employee(101, "Rahul", "IT", 35000);

        assertEquals(35000, employee.getSalary());
    }

    @Test
    void testEmployeeSalary() {
        Employee employee = new Employee(102, "Priya", "HR", 30000);

        assertTrue(employee.getSalary() > 0);
    }

    @Test
    void testEmployeeDetails() {
        Employee employee = new Employee(103, "Arun", "Finance", 40000);

        assertDoesNotThrow(() -> employee.displayDetails());
    }

    @Test
    void testInvalidSalary() {
        Employee employee = new Employee(104, "Sneha", "Development", -1000);

        assertTrue(employee.getSalary() < 0);
    }
}
