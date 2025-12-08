package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleDao vehicleDao;

    public List<Vehicle> searchVehicles(VehicleSearchCriteria criteria) {
        return vehicleDao.searchVehicles(criteria);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicleDao.create(vehicle);
    }

    public void updateVehicle(String vin, Vehicle vehicle) {
        vehicleDao.update(vin, vehicle);
    }

    public void deleteVehicle(String vin) {
        vehicleDao.delete(vin);
    }

    public Vehicle getVehicleByVin(String vin) {
        return vehicleDao.getByVin(vin);
    }
}
