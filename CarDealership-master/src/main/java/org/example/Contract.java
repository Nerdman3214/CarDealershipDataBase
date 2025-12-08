package org.example;

import java.time.LocalDate;

public abstract class Contract {
    private int id;
    private LocalDate contractDate;
    private String customerName;
    private String customerEmail;
    private int vehicleVin;
    private int vehicleYear;
    private String vehicleMake;
    private String vehicleModel;
    private String vehicleType;
    private String vehicleColor;
    private int vehicleOdometer;
    private double vehiclePrice;

    public Contract() {
        this.contractDate = LocalDate.now();
    }

    public abstract double getTotalPrice();
    public abstract double getMonthlyPayment();

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getContractDate() { return contractDate; }
    public void setContractDate(LocalDate contractDate) { this.contractDate = contractDate; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public int getVehicleVin() { return vehicleVin; }
    public void setVehicleVin(int vehicleVin) { this.vehicleVin = vehicleVin; }

    public int getVehicleYear() { return vehicleYear; }
    public void setVehicleYear(int vehicleYear) { this.vehicleYear = vehicleYear; }

    public String getVehicleMake() { return vehicleMake; }
    public void setVehicleMake(String vehicleMake) { this.vehicleMake = vehicleMake; }

    public String getVehicleModel() { return vehicleModel; }
    public void setVehicleModel(String vehicleModel) { this.vehicleModel = vehicleModel; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getVehicleColor() { return vehicleColor; }
    public void setVehicleColor(String vehicleColor) { this.vehicleColor = vehicleColor; }

    public int getVehicleOdometer() { return vehicleOdometer; }
    public void setVehicleOdometer(int vehicleOdometer) { this.vehicleOdometer = vehicleOdometer; }

    public double getVehiclePrice() { return vehiclePrice; }
    public void setVehiclePrice(double vehiclePrice) { this.vehiclePrice = vehiclePrice; }
}