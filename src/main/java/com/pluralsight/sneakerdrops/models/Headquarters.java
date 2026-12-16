package com.pluralsight.sneakerdrops.models;

public class Headquarters {
    // 2 private fields
    private String city;
    private String country;

    // Empty constructor
    public Headquarters() {}

    // Constructor with 2 parameters
    public Headquarters(String city, String country) {
        this.city = city;
        this.country = country;
    }

    // Getters/Setters
    public String getCity() {return city;}

    public Headquarters setCity(String city) {
        this.city = city;
        return this;
    }

    public String getCountry() {return country;}

    public Headquarters setCountry(String country) {
        this.country = country;
        return this;
    }
}