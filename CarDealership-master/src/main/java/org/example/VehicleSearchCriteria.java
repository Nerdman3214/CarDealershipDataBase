package org.example;

import com.pluralsight.dealership.model.Vehicle;
package com.pluralsight.dealership;

public class VehicleSearchCriteria {
    private Double minPrice;
    private Double maxPrice;
    private String make;
    private String model;
    private Integer minYear;
    private Integer maxYear;
    private String color;
    private Integer minMiles;
    private Integer maxMiles;
    private String type;

    public Double getMinPrice() { return minPrice; }
    public void setMinPrice(Double minPrice) { this.minPrice = minPrice; }

    public Double getMaxPrice() { return maxPrice; }
    public void setMaxPrice(Double maxPrice) { this.maxPrice = maxPrice; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Integer getMinYear() { return minYear; }
    public void setMinYear(Integer minYear) { this.minYear = minYear; }

    public Integer getMaxYear() { return maxYear; }
    public void setMaxYear(Integer maxYear) { this.maxYear = maxYear; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Integer getMinMiles() { return minMiles; }
    public void setMinMiles(Integer minMiles) { this.minMiles = minMiles; }

    public Integer getMaxMiles() { return maxMiles; }
    public void setMaxMiles(Integer maxMiles) { this.maxMiles = maxMiles; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}