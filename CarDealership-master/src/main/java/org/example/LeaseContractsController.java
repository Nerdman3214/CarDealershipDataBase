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

    @Autowired
    private VehicleService vehicleService;

    /**
     * GET /leases/{id}
     * Retrieve a lease contract by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<LeaseContract> getLeaseContract(@PathVariable int id) {
        LeaseContract contract = leaseService.getLeaseContractById(id);

        if (contract == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contract);
    }

    /**
     * POST /leases
     *
     * Create a new lease contract
     *
     * Example JSON:
     * {
     *   "customerName": "Jane Smith",
     *   "customerEmail": "jane@example.com",
     *   "vehicleVin": 37846
     * }
     */
    @PostMapping
    public ResponseEntity<String> createLeaseContract(@RequestBody LeaseContractRequest request) {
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
                        .body("Vehicle already sold/leased");
            }

            // Create lease contract
            LeaseContract contract = new LeaseContract();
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

            // This will throw exception if vehicle is too old
            leaseService.createLeaseContract(contract);

            // Mark vehicle as sold
            vehicle.setSold(true);
            vehicleService.updateVehicle(vehicle);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Lease contract created with ID: " + contract.getId());

        } catch (IllegalArgumentException e) {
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
 */
class LeaseContractRequest {
    private String customerName;
    private String customerEmail;
    private int vehicleVin;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public int getVehicleVin() { return vehicleVin; }
    public void setVehicleVin(int vehicleVin) { this.vehicleVin = vehicleVin; }
}