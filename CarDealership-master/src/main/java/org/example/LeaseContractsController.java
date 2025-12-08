package org.example;

import com.pluralsight.dealership.dao.LeaseDao;
import com.pluralsight.dealership.models.LeaseContract;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lease")
public class LeaseContractsController {

    private final LeaseDao leaseDao;

    public LeaseContractsController(LeaseDao leaseDao) {
        this.leaseDao = leaseDao;
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeaseContract> getById(@PathVariable int id) {
        LeaseContract lc = leaseDao.getById(id);
        return (lc != null) ? ResponseEntity.ok(lc) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody LeaseContract lc) {
        int rows = leaseDao.create(lc);
        return rows > 0 ? ResponseEntity.ok().build() : ResponseEntity.badRequest().build();
    }
}
