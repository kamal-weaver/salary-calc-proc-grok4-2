package com.example.salarycalc.model;

import java.io.Serializable;

public class SalaryResponse implements Serializable {
    private String employeeId;
    private double totalSalary;

    // Default constructor
    public SalaryResponse() {}

    public SalaryResponse(String employeeId, double totalSalary) {
        this.employeeId = employeeId;
        this.totalSalary = totalSalary;
    }

    // Getters and setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(double totalSalary) {
        this.totalSalary = totalSalary;
    }
}