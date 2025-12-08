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

    @PostMapping
    public ResponseEntity<String> addVehicle(@RequestBody Vehicle vehicle) {
        try {
            vehicleService.addVehicle(vehicle);
            return ResponseEntity.status(HttpStatus.CREATED).body("Vehicle added");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable int vin) {
        vehicleService.deleteVehicle(vin);
        return ResponseEntity.noContent().build();
    }
}