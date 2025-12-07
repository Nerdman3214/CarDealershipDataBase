package org.example;

public class SalesContract extends Contract {
    private double salesTax;
    private double recordingFee;
    private double processingFee;
    private boolean financed;

    public SalesContract() {
        super();
        this.recordingFee = 100.0;
    }

    @Override
    public double getTotalPrice() {
        double vehiclePrice = getVehiclePrice();
        this.salesTax = vehiclePrice * 0.05;
        this.processingFee = (vehiclePrice < 10000) ? 295.0 : 495.0;
        return vehiclePrice + salesTax + recordingFee + processingFee;
    }

    @Override
    public double getMonthlyPayment() {
        if (!financed) {
            return 0.0;
        }

        double principal = getTotalPrice();
        double annualRate;
        int months;

        if (getVehiclePrice() >= 10000) {
            annualRate = 0.0425;
            months = 48;
        } else {
            annualRate = 0.0525;
            months = 24;
        }

        double monthlyRate = annualRate / 12;
        double payment = principal *
                (monthlyRate * Math.pow(1 + monthlyRate, months)) /
                (Math.pow(1 + monthlyRate, months) - 1);

        return payment;
    }

    public double getSalesTax() { return salesTax; }
    public double getRecordingFee() { return recordingFee; }
    public double getProcessingFee() { return processingFee; }
    public boolean isFinanced() { return financed; }
    public void setFinanced(boolean financed) { this.financed = financed; }
}