package com.cesde.cityscooterapp.domain.model;

public class Scooter extends Vehicle {
    private Long id;
    private int batteryLevel;
    private String status;

    // Getters y Setters (Esto es lo que los hace POJO)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(int batteryLevel) { this.batteryLevel = batteryLevel; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}