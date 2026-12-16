package com.pluralsight.sneakerdrops.models;

import java.math.BigDecimal;

public class Sneaker {
    // 4 Private fields
    private int sneakerId;
    private String brand;
    private String model;
    private BigDecimal price;

    // Empty constructor
    public Sneaker() {}

    // Constructor with 4 parameters
    public Sneaker(int sneakerId, String brand, String model, BigDecimal price) {
        this.sneakerId = sneakerId;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Getters/Setters
    public int getSneakerId() {return sneakerId;}

    public Sneaker setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
        return this;
    }

    public String getBrand() {return brand;}

    public Sneaker setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public String getModel() {return model;}

    public Sneaker setModel(String model) {
        this.model = model;
        return this;
    }

    public BigDecimal getPrice() {return price;}

    public Sneaker setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }
}