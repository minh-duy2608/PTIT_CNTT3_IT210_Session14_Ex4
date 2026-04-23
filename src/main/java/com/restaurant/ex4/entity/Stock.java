package com.restaurant.ex4.entity;

public class Stock {
    private Long id;
    private String productName;
    private int quantity;
    private int version; // dùng cho optimistic locking

    public Stock() {}

    public Stock(Long id, String productName, int quantity, int version) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.version = version;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }
}
