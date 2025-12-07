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
                "SELECT vin, year, make, model, vehicle_type, color, odometer, price, sold " +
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
            sql.append(" AND vehicle_type LIKE ?");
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

    public void addVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (vin, year, make, model, vehicle_type, " +
                "color, odometer, price, sold) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vehicle.getVin());
            stmt.setInt(2, vehicle.getYear());
            stmt.setString(3, vehicle.getMake());
            stmt.setString(4, vehicle.getModel());
            stmt.setString(5, vehicle.getVehicleType());
            stmt.setString(6, vehicle.getColor());
            stmt.setInt(7, vehicle.getOdometer());
            stmt.setDouble(8, vehicle.getPrice());
            stmt.setBoolean(9, vehicle.isSold());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error adding vehicle", e);
        }
    }

    public void updateVehicle(Vehicle vehicle) {
        String sql = "UPDATE vehicles SET year=?, make=?, model=?, vehicle_type=?, " +
                "color=?, odometer=?, price=?, sold=? WHERE vin=?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vehicle.getYear());
            stmt.setString(2, vehicle.getMake());
            stmt.setString(3, vehicle.getModel());
            stmt.setString(4, vehicle.getVehicleType());
            stmt.setString(5, vehicle.getColor());
            stmt.setInt(6, vehicle.getOdometer());
            stmt.setDouble(7, vehicle.getPrice());
            stmt.setBoolean(8, vehicle.isSold());
            stmt.setInt(9, vehicle.getVin());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error updating vehicle", e);
        }
    }

    public void deleteVehicle(int vin) {
        String sql = "DELETE FROM vehicles WHERE vin = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vin);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting vehicle", e);
        }
    }

    public Vehicle getVehicleByVin(int vin) {
        String sql = "SELECT vin, year, make, model, vehicle_type, color, " +
                "odometer, price, sold FROM vehicles WHERE vin = ?";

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

    private Vehicle extractVehicleFromResultSet(ResultSet rs) throws SQLException {
        Vehicle vehicle = new Vehicle();
        vehicle.setVin(rs.getInt("vin"));
        vehicle.setYear(rs.getInt("year"));
        vehicle.setMake(rs.getString("make"));
        vehicle.setModel(rs.getString("model"));
        vehicle.setVehicleType(rs.getString("vehicle_type"));
        vehicle.setColor(rs.getString("color"));
        vehicle.setOdometer(rs.getInt("odometer"));
        vehicle.setPrice(rs.getDouble("price"));
        vehicle.setSold(rs.getBoolean("sold"));
        return vehicle;
    }
}