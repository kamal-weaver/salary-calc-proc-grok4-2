package com.example.salarycalc.model;

public class SalaryRequest {
    private String employeeId;
    private double baseSalary;
    private double bonusPercentage;

    public SalaryRequest() {}

    public SalaryRequest(String employeeId, double baseSalary, double bonusPercentage) {
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
        this.bonusPercentage = bonusPercentage;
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

    public double getBonusPercentage() {
        return bonusPercentage;
    }

    public void setBonusPercentage(double bonusPercentage) {
        this.bonusPercentage = bonusPercentage;
    }
}
