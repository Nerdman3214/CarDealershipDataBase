package org.example;

import com.pluralsight.dealership.models.SalesContract;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

@Component
public class SalesDao {

    private final JdbcTemplate jdbcTemplate;

    public SalesDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<SalesContract> mapper = (rs, rowNum) -> {
        SalesContract sc = new SalesContract();
        sc.setId(rs.getInt("id"));
        sc.setDate(rs.getString("date"));
        sc.setCustomerName(rs.getString("customer_name"));
        sc.setCustomerEmail(rs.getString("customer_email"));
        sc.setVin(rs.getString("vin"));
        sc.setVehiclePrice(rs.getDouble("vehicle_price"));
        sc.setFinance(rs.getBoolean("finance"));
        return sc;
    };

    public SalesContract getById(int id) {
        String sql = "SELECT * FROM sales_contracts WHERE id = ?";
        return jdbcTemplate.query(sql, mapper, id).stream().findFirst().orElse(null);
    }

    public int create(SalesContract sc) {
        String sql = """
            INSERT INTO sales_contracts (date, customer_name, customer_email, vin, vehicle_price, finance, total_price, monthly_payment)
            VALUES (?,?,?,?,?,?,?,?)
        """;
        return jdbcTemplate.update(sql,
                sc.getDate(), sc.getCustomerName(), sc.getCustomerEmail(), sc.getVin(),
                sc.getVehiclePrice(), sc.isFinance(), sc.getTotalPrice(), sc.getMonthlyPayment());
    }
}
