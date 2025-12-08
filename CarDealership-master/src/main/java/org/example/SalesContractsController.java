package org.example;

import com.pluralsight.dealership.dao.SalesDao;
import com.pluralsight.dealership.models.SalesContract;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SalesContractsController {

    private final SalesDao salesDao;

    public SalesContractsController(SalesDao salesDao) {
        this.salesDao = salesDao;
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalesContract> getById(@PathVariable int id) {
        SalesContract sc = salesDao.getById(id);
        return (sc != null) ? ResponseEntity.ok(sc) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody SalesContract sc) {
        int rows = salesDao.create(sc);
        return rows > 0 ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }
}
