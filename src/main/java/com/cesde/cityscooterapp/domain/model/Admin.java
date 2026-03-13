package com.cesde.cityscooterapp.domain.model;

public class Admin extends User {
    private String employeeId;
    private String role; // Ej: SuperAdmin, Maintenance

    // Getters y Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}