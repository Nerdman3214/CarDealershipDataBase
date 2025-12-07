package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SalesContractsController {

    @Autowired
    private SalesContractService salesService;

    @Autowired
    private VehicleService vehicleService;

    /**
     * GET /sales/{id}
     * Retrieve a sales contract by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<SalesContract> getSalesContract(@PathVariable int id) {
        SalesContract contract = salesService.getSalesContractById(id);

        if (contract == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contract);
    }

    /**
     * POST /sales
     *
     * Create a new sales contract
     *
     * Example JSON:
     * {
     *   "customerName": "John Doe",
     *   "customerEmail": "john@example.com",
     *   "vehicleVin": 10112,
     *   "financed": true
     * }
     */
    @PostMapping
    public ResponseEntity<String> createSalesContract(@RequestBody SalesContractRequest request) {
        try {
            // Get vehicle details
            Vehicle vehicle = vehicleService.getVehicleByVin(request.getVehicleVin());

            if (vehicle == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("Vehicle not found");
            }

            if (vehicle.isSold()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Vehicle already sold");
            }

            // Create sales contract
            SalesContract contract = new SalesContract();
            contract.setCustomerName(request.getCustomerName());
            contract.setCustomerEmail(request.getCustomerEmail());
            contract.setVehicleVin(vehicle.getVin());
            contract.setVehicleYear(vehicle.getYear());
            contract.setVehicleMake(vehicle.getMake());
            contract.setVehicleModel(vehicle.getModel());
            contract.setVehicleType(vehicle.getVehicleType());
            contract.setVehicleColor(vehicle.getColor());
            contract.setVehicleOdometer(vehicle.getOdometer());
            contract.setVehiclePrice(vehicle.getPrice());
            contract.setFinanced(request.isFinanced());

            salesService.createSalesContract(contract);

            // Mark vehicle as sold
            vehicle.setSold(true);
            vehicleService.updateVehicle(vehicle);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Sales contract created with ID: " + contract.getId());

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error creating sales contract: " + e.getMessage());
        }
    }
}

/**
 * Request DTO for creating sales contracts
 * This simplifies the JSON clients need to send
 */
class SalesContractRequest {
    private String customerName;
    private String customerEmail;
    private int vehicleVin;
    private boolean financed;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public int getVehicleVin() { return vehicleVin; }
    public void setVehicleVin(int vehicleVin) { this.vehicleVin = vehicleVin; }

    public boolean isFinanced() { return financed; }
    public void setFinanced(boolean financed) { this.financed = financed; }
}