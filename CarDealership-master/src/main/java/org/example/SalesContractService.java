package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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