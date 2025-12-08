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

    /**
     * Search vehicles with dynamic criteria
     */
    public List<Vehicle> searchVehicles(VehicleSearchCriteria criteria) {
        List<Vehicle> vehicles = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT vin, year, make, model, type, color, odometer, price " +
                        "FROM vehicles WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (criteria.getMinPrice() != null) {
            sql.append(" AND price >= ?");
            params.add(criteria.getMinPrice());
        }
        if (criteria.getMaxPrice() != null) {
            sql.append(" AND price <= ?");
            params.add(criteria.getMaxPrice());
        }
        if (criteria.getMake() != null && !criteria.getMake().isEmpty()) {
            sql.append(" AND make LIKE ?");
            params.add("%" + criteria.getMake() + "%");
        }
        if (criteria.getModel() != null && !criteria.getModel().isEmpty()) {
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
        if (criteria.getColor() != null && !criteria.getColor().isEmpty()) {
            sql.append(" AND color LIKE ?");
            params.add("%" + criteria.getColor() + "%");
        }
        if (criteria.getMinMiles() != null) {
            sql.append(" AND odometer >= ?");
            params.add(criteria.getMinMiles());
        }
        if (criteria.getMaxMiles() != null) {
            sql.append(" AND odometer <= ?");
            params.add(criteria.getMaxMiles());
        }
        if (criteria.getType() != null && !criteria.getType().isEmpty()) {
            sql.append(" AND type LIKE ?");
            params.add("%" + criteria.getType() + "%");
        }

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                vehicles.add(extractVehicleFromResultSet(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error searching vehicles", e);
        }

        return vehicles;
    }

    /**
     * Get vehicle by VIN
     */
    public Vehicle getByVin(int vin) {
        String sql = "SELECT vin, year, make, model, type, color, odometer, price " +
                "FROM vehicles WHERE vin = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vin);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extractVehicleFromResultSet(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Error getting vehicle", e);
        }
    }

    /**
     * Create/Insert a new vehicle
     */
    public int create(Vehicle vehicle) {