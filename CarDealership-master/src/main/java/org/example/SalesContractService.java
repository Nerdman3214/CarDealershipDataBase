package org.example;

public class SalesContractService {
    private SalesContractDao salesDao;

    public SalesContractService(SalesContractDao salesDao) {
        this.salesDao = salesDao;
    }

    public void createSalesContract(SalesContract contract) {
        // You can add validation here if needed
        // For example: validate customer email format, vehicle price > 0, etc.
        salesDao.saveSalesContract(contract);
    }

    public SalesContract getSalesContractById(int id) {
        return salesDao.getSalesContractById(id);
    }
}