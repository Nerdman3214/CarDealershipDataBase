package org.example;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class VehicleDao {

    private final JdbcTemplate jdbcTemplate;

    public VehicleDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Vehicle> mapper = (rs, rowNum) -> {
        Vehicle v = new Vehicle();
        v.setId(rs.getInt("id"));
        v.setVin(rs.getString("vin"));
        v.setYear(rs.getInt("year"));
        v.setMake(rs.getString("make"));
        v.setModel(rs.getString("model"));
        v.setType(rs.getString("type"));
        v.setColor(rs.getString("color"));
        v.setOdometer(rs.getInt("odometer"));
        v.setPrice(rs.getDouble("price"));
        return v;
    };

    public List<Vehicle> search(
            Double minPrice, Double maxPrice,
            String make, String model,
            Integer minYear, Integer maxYear,
            String color, Integer minMiles, Integer maxMiles,
            String type) {

        StringBuilder sql = new StringBuilder("SELECT * FROM vehicles WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (minPrice != null) { sql.append(" AND price >= ?"); params.add(minPrice); }
        if (maxPrice != null) { sql.append(" AND price <= ?"); params.add(maxPrice); }
        if (make != null && !make.isBlank()) { sql.append(" AND LOWER(make) = LOWER(?)"); params.add(make); }
        if (model != null && !model.isBlank()) { sql.append(" AND LOWER(model) = LOWER(?)"); params.add(model); }
        if (minYear != null) { sql.append(" AND year >= ?"); params.add(minYear); }
        if (maxYear != null) { sql.append(" AND year <= ?"); params.add(maxYear); }
        if (color != null && !color.isBlank()) { sql.append(" AND LOWER(color) = LOWER(?)"); params.add(color); }
        if (minMiles != null) { sql.append(" AND odometer >= ?"); params.add(minMiles); }
        if (maxMiles != null) { sql.append(" AND odometer <= ?"); params.add(maxMiles); }
        if (type != null && !type.isBlank()) { sql.append(" AND LOWER(type) = LOWER(?)"); params.add(type); }

        sql.append(" ORDER BY price ASC");

        return jdbcTemplate.query(sql.toString(), params.toArray(), mapper);
    }

    public Vehicle getById(int id) {
        String sql = "SELECT * FROM vehicles WHERE id = ?";
        List<Vehicle> result = jdbcTemplate.query(sql, mapper, id);
        return result.isEmpty() ? null : result.get(0);
    }

    public int create(Vehicle v) {
        String sql = "INSERT INTO vehicles (vin, year, make, model, type, color, odometer, price) VALUES (?,?,?,?,?,?,?,?)";
        return jdbcTemplate.update(sql, v.getVin(), v.getYear(), v.getMake(), v.getModel(),
                v.getType(), v.getColor(), v.getOdometer(), v.getPrice());
    }

    public int update(int id, Vehicle v) {
        String sql = "UPDATE vehicles SET vin=?, year=?, make=?, model=?, type=?, color=?, odometer=?, price=? WHERE id=?";
        return jdbcTemplate.update(sql, v.getVin(), v.getYear(), v.getMake(), v.getModel(),
                v.getType(), v.getColor(), v.getOdometer(), v.getPrice(), id);
    }

    public int delete(int id) {
        String sql = "DELETE FROM vehicles WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }
}
