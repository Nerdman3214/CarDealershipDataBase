package org.example;

import java.util.List;

public class VehicleService {
    private VehicleDao vehicleDao;

    public VehicleService(VehicleDao vehicleDao) {
        this.vehicleDao = vehicleDao;
    }

    public List<Vehicle> searchVehicles(VehicleSearchCriteria criteria) {
        return vehicleDao.searchVehicles(criteria);
    }

    public void addVehicle(Vehicle vehicle) {
        vehicleDao.addVehicle(vehicle);
    }

    public void updateVehicle(Vehicle vehicle) {
        vehicleDao.updateVehicle(vehicle);
    }

    public void deleteVehicle(int vin) {
        vehicleDao.deleteVehicle(vin);
    }

    public Vehicle getVehicleByVin(int vin) {
        return vehicleDao.getVehicleByVin(vin);
    }
}