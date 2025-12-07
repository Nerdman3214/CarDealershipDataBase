package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehiclesController {

    @Autowired
    private VehicleService vehicleService;

    /**
     * GET /vehicles?minPrice=1000&maxPrice=50000&make=Ford&model=F-150...
     */
    @GetMapping
    public List<Vehicle> searchVehicles(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Integer minYear,
            @RequestParam(required = false) Integer maxYear,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) Integer minMiles,
            @RequestParam(required = false) Integer maxMiles,
            @RequestParam(required = false) String type) {

        VehicleSearchCriteria criteria = new VehicleSearchCriteria();
        criteria.setMinPrice(minPrice);
        criteria.setMaxPrice(maxPrice);
        criteria.setMake(make);
        criteria.setModel(model);
        criteria.setMinYear(minYear);
        criteria.setMaxYear(maxYear);
        criteria.setColor(color);
        criteria.setMinMiles(minMiles);
        criteria.setMaxMiles(maxMiles);
        criteria.setType(type);

        return vehicleService.searchVehicles(criteria);
    }

    /**
     * GET /vehicles/{vin}
     * Example: http://localhost:8080/vehicles/10112
     */
    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable int vin) {
        Vehicle vehicle = vehicleService.getVehicleByVin(vin);

        if (vehicle == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vehicle);
    }

    /**
     * POST /vehicles
     *
     * Example JSON:
     * {
     *   "vin": 99999,
     *   "year": 2023,
     *   "make": "Tesla",
     *   "model": "Model 3",
     *   "vehicleType": "Sedan",
     *   "color": "White",
     *   "odometer": 100,
     *   "price": 45000.00
     * }
     */
    @PostMapping
    public ResponseEntity<String> addVehicle(@RequestBody Vehicle vehicle) {
        try {
            vehicleService.addVehicle(vehicle);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Vehicle added successfully");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error adding vehicle: " + e.getMessage());
        }
    }

    /**
     * PUT /vehicles/{vin}
     * Example: PUT http://localhost:8080/vehicles/10112
     */
    @PutMapping("/{vin}")
    public ResponseEntity<String> updateVehicle(
            @PathVariable int vin,
            @RequestBody Vehicle vehicle) {
        try {
            vehicle.setVin(vin);
            vehicleService.updateVehicle(vehicle);
            return ResponseEntity.ok("Vehicle updated successfully");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error updating vehicle: " + e.getMessage());
        }
    }

    /**
     * DELETE /vehicles/{vin}
     * Example: DELETE http://localhost:8080/vehicles/10112
     */
    @DeleteMapping("/{vin}")
    public ResponseEntity<String> deleteVehicle(@PathVariable int vin) {
        try {
            vehicleService.deleteVehicle(vin);
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .build();
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error deleting vehicle: " + e.getMessage());
        }
    }
}