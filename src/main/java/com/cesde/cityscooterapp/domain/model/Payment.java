package com.cesde.cityscooterapp.domain.model;

public class Payment {
    private Long id;
    private Double amount;
    private String paymentMethod; // Ej: Tarjeta, PayPal
    private String status; // Ej: Completado, Pendiente

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}