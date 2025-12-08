package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leases")
public class LeaseContractsController {

    @Autowired
    private LeaseContractService leaseService;

    /**
     * GET /leases/{id}
     * Retrieve a lease contract by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<LeaseContract> getById(@PathVariable int id) {
        LeaseContract contract = leaseService.getLeaseContractById(id);
        return (contract != null) ? ResponseEntity.ok(contract) : ResponseEntity.notFound().build();
    }

    /**
     * POST /leases
     * Create a new lease contract
     *
     * Example JSON:
     * {
     *   "customerName": "Jane Smith",
     *   "customerEmail": "jane@example.com",
     *   "vehicleVin": 10112,
     *   "vehiclePrice": 15000.00
     * }
     */
    @PostMapping
    public ResponseEntity<String> create(@RequestBody LeaseContractRequest request) {
        try {
            LeaseContract contract = new LeaseContract();
            contract.setCustomerName(request.getCustomerName());
            contract.setCustomerEmail(request.getCustomerEmail());
            contract.setVehicleVin(request.getVehicleVin());
            contract.setVehiclePrice(request.getVehiclePrice());

            leaseService.createLeaseContract(contract);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Lease contract created with ID: " + contract.getId());

        } catch (IllegalArgumentException e) {
            // This catches the "vehicle too old" error
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error creating lease contract: " + e.getMessage());
        }
    }
}

/**
 * Request DTO for creating lease contracts
 * Simplifies the JSON clients need to send
 */
class LeaseContractRequest {
    private String customerName;
    private String customerEmail;
    private int vehicleVin;
    private double vehiclePrice;

    // Getters and Setters
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public int getVehicleVin() { return vehicleVin; }
    public void setVehicleVin(int vehicleVin) { this.vehicleVin = vehicleVin; }

    public double getVehiclePrice() { return vehiclePrice; }
    public void setVehiclePrice(double vehiclePrice) { this.vehiclePrice = vehiclePrice; }
}