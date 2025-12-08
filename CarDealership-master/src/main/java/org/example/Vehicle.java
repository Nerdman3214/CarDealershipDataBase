package org.example;

public class Vehicle {
    private int id;          // PK
    private String vin;
    private int year;
    private String make;
    private String model;
    private String type;     // e.g., "SUV", "truck", "sedan"
    private String color;
    private int odometer;
    private double price;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getOdometer() { return odometer; }
    public void setOdometer(int odometer) { this.odometer = odometer; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
