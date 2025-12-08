package org.example;

public abstract class Contract {
    private int id; // PK
    private String date; // yyyyMMdd or ISO
    private String customerName;
    private String customerEmail;
    private String vin;

    public Contract() {}

    public Contract(String date, String customerName, String customerEmail, String vin) {
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vin = vin;
    }

    public abstract double getTotalPrice();
    public abstract double getMonthlyPayment();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }
}
