package org.example;

public class LeaseContract extends Contract {
    private double vehiclePrice;

    public LeaseContract() {}

    public LeaseContract(String date, String customerName, String customerEmail, String vin,
                         double vehiclePrice) {
        super(date, customerName, customerEmail, vin);
        this.vehiclePrice = vehiclePrice;
    }

    public double getExpectedEndingValue() { return vehiclePrice * 0.50; }
    public double getLeaseFee() { return vehiclePrice * 0.07; }

    @Override
    public double getTotalPrice() {
        return getExpectedEndingValue() + getLeaseFee();
    }

    @Override
    public double getMonthlyPayment() {
        double principal = getTotalPrice();
        double rate = 0.04;
        int months = 36;
        double monthlyRate = rate / 12.0;
        return principal * (monthlyRate / (1 - Math.pow(1 + monthlyRate, -months)));
    }

    public double getVehiclePrice() { return vehiclePrice; }
    public void setVehiclePrice(double vehiclePrice) { this.vehiclePrice = vehiclePrice; }
}
