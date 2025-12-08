package org.example;

public class LeaseContract extends Contract {
    private double expectedEndingValue;
    private double leaseFee;

    public LeaseContract() {
        super();
    }

    @Override
    public double getTotalPrice() {
        double vehiclePrice = getVehiclePrice();
        this.expectedEndingValue = vehiclePrice * 0.50;
        this.leaseFee = vehiclePrice * 0.07;
        return (vehiclePrice - expectedEndingValue) + leaseFee;
    }

    @Override
    public double getMonthlyPayment() {
        double principal = getTotalPrice();
        double annualRate = 0.04;
        int months = 36;

        double monthlyRate = annualRate / 12;
        double payment = principal *
                (monthlyRate * Math.pow(1 + monthlyRate, months)) /
                (Math.pow(1 + monthlyRate, months) - 1);

        return payment;
    }

    public double getExpectedEndingValue() { return expectedEndingValue; }
    public double getLeaseFee() { return leaseFee; }
}