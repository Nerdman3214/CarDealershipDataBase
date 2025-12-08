package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SalesContractsController {

    @Autowired
    private SalesContractService salesService;

    @GetMapping("/{id}")
    public ResponseEntity<SalesContract> getById(@PathVariable int id) {
        SalesContract contract = salesService.getSalesContractById(id);
        return (contract != null) ? ResponseEntity.ok(contract) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody SalesContractRequest request) {
        SalesContract contract = new SalesContract();
        contract.setCustomerName(request.getCustomerName());
        contract.setCustomerEmail(request.getCustomerEmail());
        contract.setVehicleVin(request.getVehicleVin());
        contract.setVehiclePrice(request.getVehiclePrice());
        contract.setFinanced(request.isFinanced());

        salesService.createSalesContract(contract);
        return ResponseEntity.status(HttpStatus.CREATED).body("Sales contract created");
    }
}

class SalesContractRequest {
    private String customerName;
    private String customerEmail;
    private int vehicleVin;
    private double vehiclePrice;
    private boolean financed;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public int getVehicleVin() { return vehicleVin; }
    public void setVehicleVin(int vehicleVin) { this.vehicleVin = vehicleVin; }

    public double getVehiclePrice() { return vehiclePrice; }
    public void setVehiclePrice(double vehiclePrice) { this.vehiclePrice = vehiclePrice; }

    public boolean isFinanced() { return financed; }
    public void setFinanced(boolean financed) { this.financed = financed; }
}