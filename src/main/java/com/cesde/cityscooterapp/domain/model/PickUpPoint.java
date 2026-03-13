package com.cesde.cityscooterapp.domain.model;

import java.util.List;

public class PickUpPoint {
    private Long id;
    private String address;
    private int capacity;
    private List<Scooter> availableScooters;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public List<Scooter> getAvailableScooters() { return availableScooters; }
    public void setAvailableScooters(List<Scooter> availableScooters) { this.availableScooters = availableScooters; }
}