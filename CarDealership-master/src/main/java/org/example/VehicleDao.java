package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class VehicleDao {

    private final DataSource dataSource;

    @Autowired
    public VehicleDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Vehicle> searchVehicles(VehicleSearchCriteria criteria) {
        List<Vehicle> vehicles = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT * FROM vehicles WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (criteria.getMake() != null) {
            sql.append(" AND make LIKE ?");
            params.add("%" + criteria.getMake() + "%");
        }
        if (criteria.getModel() != null) {
            sql.append(" AND model LIKE ?");
            params.add("%" + criteria.getModel() + "%");
        }
        if (criteria.getMinYear() != null) {
            sql.append(" AND year >= ?");
            params.add(criteria.getMinYear());
        }
        if (criteria.getMaxYear() != null) {
            sql.append(" AND year <= ?");
            params.add(criteria.getMaxYear());
        }

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                vehicles.add(extractVehicle(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error searching vehicles", e);
        }

        return vehicles;
    }

    public Vehicle getByVin(String vin) {
        String sql = "SELECT * FROM vehicles WHERE vin = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vin);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extractVehicle(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching vehicle", e);
        }

        return null;
    }

    public int create(Vehicle v) {
        String sql = """
            INSERT INTO vehicles (vin, year, make, model, type, color, odometer, price)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, v.getVin());
            stmt.setInt(2, v.getYear());
            stmt.setString(3, v.getMake());
            stmt.setString(4, v.getModel());
            stmt.setString(5, v.getType());
            stmt.setString(6, v.getColor());
            stmt.setInt(7, v.getOdometer());
            stmt.setDouble(8, v.getPrice());

            return stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error creating vehicle", e);
        }
    }

    public int delete(String vin) {
        String sql = "DELETE FROM vehicles WHERE vin = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vin);
            return stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting vehicle", e);
        }
    }

    private Vehicle extractVehicle(ResultSet rs) throws SQLException {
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
    }
}
