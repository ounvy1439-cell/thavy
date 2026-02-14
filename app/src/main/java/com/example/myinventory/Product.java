package com.example.myinventory;

public class Product {
    private String id;
    private String name;
    private int quantity;
    private int minThreshold; // សម្រាប់ Reorder alert

    public Product(String id, String name, int quantity, int minThreshold) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.minThreshold = minThreshold;
    }

    // Check ប្រសិនបើទំនិញជិតអស់ពីស្តុក
    public boolean isLowStock() {
        return this.quantity <= this.minThreshold;
    }

    // Getters and Setters ...
}
