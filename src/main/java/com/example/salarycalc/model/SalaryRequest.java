package com.example.salarycalc.model;

import java.io.Serializable;

public class SalaryRequest implements Serializable {
    private String employeeId;
    private double baseSalary;
    private double bonus;

    // Default constructor
    public SalaryRequest() {}

    public SalaryRequest(String employeeId, double baseSalary, double bonus) {
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    // Getters and setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}