package org.example;

import org.apache.commons.dbcp2.BasicDataSource;
import javax.sql.DataSource;

public class DatabaseConfiguration {

    private BasicDataSource dataSource;

    public DatabaseConfiguration() {
        dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/car_dealership");
        dataSource.setUsername("root");
        dataSource.setPassword("YOUR_MYSQL_PASSWORD_HERE"); // ⚠️ CHANGE THIS!
        dataSource.setMinIdle(5);
        dataSource.setMaxIdle(10);
        dataSource.setMaxTotal(20);
    }

    public DataSource getDataSource() {
        return dataSource;
    }

    public void close() {
        try {
            dataSource.close();
        } catch (Exception e) {
            System.err.println("Error closing data source: " + e.getMessage());
        }
    }
}