package com.pluralsight.sneakerdrops.models;

public class Brand {
    // 3 private fields
    private int brandId;
    private String name;
    private Headquarters headquarters;

    // Empty constructor
    public Brand() {}

    // Constructor with 3 parameters
    public Brand(int brandId, String name, Headquarters headquarters) {
        this.brandId = brandId;
        this.name = name;
        this.headquarters = headquarters;
    }

    // Getters/Setters
    public int getBrandId() {return brandId;}

    public Brand setBrandId(int brandId) {
        this.brandId = brandId;
        return this;
    }

    public String getName() {return name;}

    public Brand setName(String name) {
        this.name = name;
        return this;
    }

    public Headquarters getHeadquarters() {return headquarters;}

    public Brand setHeadquarters(Headquarters headquarters) {
        this.headquarters = headquarters;
        return this;
    }
}