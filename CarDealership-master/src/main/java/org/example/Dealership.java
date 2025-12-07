package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

/**
 * Spring Boot Services with @Service annotation
 *
 * @Service is a specialization of @Component
 * Indicates this class contains business logic
 */

@Service
public class VehicleService {

    private final VehicleDao vehicleDao;

    @Autowired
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

@Service
public class SalesContractService {

    private final SalesContractDao salesDao;

    @Autowired
    public SalesContractService(SalesContractDao salesDao) {
        this.salesDao = salesDao;
    }

    public void createSalesContract(SalesContract contract) {
        salesDao.saveSalesContract(contract);
    }

    public SalesContract getSalesContractById(int id) {
        return salesDao.getSalesContractById(id);
    }
}

@Service
public class LeaseContractService {

    private final LeaseContractDao leaseDao;

    @Autowired
    public LeaseContractService(LeaseContractDao leaseDao) {
        this.leaseDao = leaseDao;
    }

    public void createLeaseContract(LeaseContract contract) {
        // Validation: Can't lease vehicles more than 3 years old
        int currentYear = LocalDate.now().getYear();
        if (currentYear - contract.getVehicleYear() > 3) {
            throw new IllegalArgumentException(
                    "Cannot lease vehicles more than 3 years old");
        }

        leaseDao.saveLeaseContract(contract);
    }

    public LeaseContract getLeaseContractById(int id) {
        return leaseDao.getLeaseContractById(id);
    }
}