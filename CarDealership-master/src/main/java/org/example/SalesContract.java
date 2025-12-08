package org.example;

public class SalesContract extends Contract {
    private double vehiclePrice;
    private boolean finance;

    public SalesContract() {}

    public SalesContract(String date, String customerName, String customerEmail, String vin,
                         double vehiclePrice, boolean finance) {
        super(date, customerName, customerEmail, vin);
        this.vehiclePrice = vehiclePrice;
        this.finance = finance;
    }

    public double getSalesTax() { return vehiclePrice * 0.05; } // 5%
    public double getRecordingFee() { return 100.0; }
    public double getProcessingFee() { return vehiclePrice < 10000 ? 295.0 : 495.0; }

    @Override
    public double getTotalPrice() {
        return vehiclePrice + getSalesTax() + getRecordingFee() + getProcessingFee();
    }

    @Override
    public double getMonthlyPayment() {
        if (!finance) return 0.0;
        double principal = getTotalPrice();
        double rate = (vehiclePrice >= 10000) ? 0.0425 : 0.0525;
        int months = (vehiclePrice >= 10000) ? 48 : 24;
        double monthlyRate = rate / 12.0;
        return principal * (monthlyRate / (1 - Math.pow(1 + monthlyRate, -months)));
    }

    public double getVehiclePrice() { return vehiclePrice; }
    public void setVehiclePrice(double vehiclePrice) { this.vehiclePrice = vehiclePrice; }

    public boolean isFinance() { return finance; }
    public void setFinance(boolean finance) { this.finance = finance; }
}
