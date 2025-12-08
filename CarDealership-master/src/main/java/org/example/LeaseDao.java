package org.example;

import com.pluralsight.dealership.models.LeaseContract;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

@Component
public class LeaseDao {

    private final JdbcTemplate jdbcTemplate;

    public LeaseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<LeaseContract> mapper = (rs, rowNum) -> {
        LeaseContract lc = new LeaseContract();
        lc.setId(rs.getInt("id"));
        lc.setDate(rs.getString("date"));
        lc.setCustomerName(rs.getString("customer_name"));
        lc.setCustomerEmail(rs.getString("customer_email"));
        lc.setVin(rs.getString("vin"));
        lc.setVehiclePrice(rs.getDouble("vehicle_price"));
        return lc;
    };

    public LeaseContract getById(int id) {
        String sql = "SELECT * FROM lease_contracts WHERE id = ?";
        return jdbcTemplate.query(sql, mapper, id).stream().findFirst().orElse(null);
    }

    public int create(LeaseContract lc) {
        String sql = """
            INSERT INTO lease_contracts (date, customer_name, customer_email, vin, vehicle_price, expected_ending_value, lease_fee, total_price, monthly_payment)
            VALUES (?,?,?,?,?,?,?,?,?)
        """;
        return jdbcTemplate.update(sql,
                lc.getDate(), lc.getCustomerName(), lc.getCustomerEmail(), lc.getVin(),
                lc.getVehiclePrice(), lc.getExpectedEndingValue(), lc.getLeaseFee(),
                lc.getTotalPrice(), lc.getMonthlyPayment());
    }
}
