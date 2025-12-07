package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.*;

@Component
public class LeaseContractDao {

    private final DataSource dataSource;

    @Autowired
    public LeaseContractDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void saveLeaseContract(LeaseContract contract) {
        String sql = "INSERT INTO lease_contracts " +
                "(contract_date, customer_name, customer_email, vehicle_vin, " +
                "vehicle_year, vehicle_make, vehicle_model, vehicle_type, " +
                "vehicle_color, vehicle_odometer, vehicle_price, " +
                "expected_ending_value, lease_fee, total_price, monthly_payment) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDate(1, Date.valueOf(contract.getContractDate()));
            stmt.setString(2, contract.getCustomerName());
            stmt.setString(3, contract.getCustomerEmail());
            stmt.setInt(4, contract.getVehicleVin());
            stmt.setInt(5, contract.getVehicleYear());
            stmt.setString(6, contract.getVehicleMake());
            stmt.setString(7, contract.getVehicleModel());
            stmt.setString(8, contract.getVehicleType());
            stmt.setString(9, contract.getVehicleColor());
            stmt.setInt(10, contract.getVehicleOdometer());
            stmt.setDouble(11, contract.getVehiclePrice());
            stmt.setDouble(12, contract.getExpectedEndingValue());
            stmt.setDouble(13, contract.getLeaseFee());
            stmt.setDouble(14, contract.getTotalPrice());
            stmt.setDouble(15, contract.getMonthlyPayment());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                contract.setId(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error saving lease contract", e);
        }
    }

    public LeaseContract getLeaseContractById(int id) {
        String sql = "SELECT * FROM lease_contracts WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extractLeaseContractFromResultSet(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Error getting lease contract", e);
        }
    }

    private LeaseContract extractLeaseContractFromResultSet(ResultSet rs)
            throws SQLException {
        LeaseContract contract = new LeaseContract();
        contract.setId(rs.getInt("id"));
        contract.setContractDate(rs.getDate("contract_date").toLocalDate());
        contract.setCustomerName(rs.getString("customer_name"));
        contract.setCustomerEmail(rs.getString("customer_email"));
        contract.setVehicleVin(rs.getInt("vehicle_vin"));
        contract.setVehicleYear(rs.getInt("vehicle_year"));
        contract.setVehicleMake(rs.getString("vehicle_make"));
        contract.setVehicleModel(rs.getString("vehicle_model"));
        contract.setVehicleType(rs.getString("vehicle_type"));
        contract.setVehicleColor(rs.getString("vehicle_color"));
        contract.setVehicleOdometer(rs.getInt("vehicle_odometer"));
        contract.setVehiclePrice(rs.getDouble("vehicle_price"));
        return contract;
    }
}