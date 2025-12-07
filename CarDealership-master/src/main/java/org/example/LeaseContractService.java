package org.example;

import java.time.LocalDate;

public class LeaseContractService {
    private LeaseContractDao leaseDao;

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