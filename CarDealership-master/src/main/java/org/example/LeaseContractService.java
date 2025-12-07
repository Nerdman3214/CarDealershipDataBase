package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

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