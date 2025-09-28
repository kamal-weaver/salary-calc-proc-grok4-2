package com.example.salarycalc.model;

public class SalaryResponse {
    private String employeeId;
    private double calculatedSalary;

    public SalaryResponse() {}

    public SalaryResponse(String employeeId, double calculatedSalary) {
        this.employeeId = employeeId;
        this.calculatedSalary = calculatedSalary;
    }

    // Getters and setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getCalculatedSalary() {
        return calculatedSalary;
    }

    public void setCalculatedSalary(double calculatedSalary) {
        this.calculatedSalary = calculatedSalary;
    }
}
