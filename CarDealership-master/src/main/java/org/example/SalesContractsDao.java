package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.*;

@Component
public class SalesContractDao {

    private final DataSource dataSource;

    @Autowired
    public SalesContractDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void saveSalesContract(SalesContract contract) {
        String sql = "INSERT INTO sales_contracts " +
                "(contract_date, customer_name, customer_email, vehicle_vin, " +
                "vehicle_year, vehicle_make, vehicle_model, vehicle_type, " +
                "vehicle_color, vehicle_odometer, vehicle_price, " +
                "sales_tax, recording_fee, processing_fee, total_price, " +
                "financed, monthly_payment) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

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
            stmt.setDouble(12, contract.getSalesTax());
            stmt.setDouble(13, contract.getRecordingFee());
            stmt.setDouble(14, contract.getProcessingFee());
            stmt.setDouble(15, contract.getTotalPrice());
            stmt.setBoolean(16, contract.isFinanced());
            stmt.setDouble(17, contract.getMonthlyPayment());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                contract.setId(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error saving sales contract", e);
        }
    }

    public SalesContract getSalesContractById(int id) {
        String sql = "SELECT * FROM sales_contracts WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extractSalesContractFromResultSet(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Error getting sales contract", e);
        }
    }

    private SalesContract extractSalesContractFromResultSet(ResultSet rs)
            throws SQLException {
        SalesContract contract = new SalesContract();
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
        contract.setFinanced(rs.getBoolean("financed"));
        return contract;
    }
}