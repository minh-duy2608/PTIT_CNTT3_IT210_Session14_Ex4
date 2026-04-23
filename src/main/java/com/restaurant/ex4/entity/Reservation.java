package com.restaurant.ex4.entity;

import java.time.LocalDateTime;

public class Reservation {
    private Long id;
    private Long productId;
    private String customerName;
    private int quantity;
    private LocalDateTime expiryTime;

    public Reservation() {}

    public Reservation(Long id, Long productId, String customerName, int quantity, LocalDateTime expiryTime) {
        this.id = id;
        this.productId = productId;
        this.customerName = customerName;
        this.quantity = quantity;
        this.expiryTime = expiryTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(LocalDateTime expiryTime) {
        this.expiryTime = expiryTime;
    }
}
