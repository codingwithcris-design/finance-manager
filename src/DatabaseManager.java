package src;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    public Connection connect() {
        Connection conn = null;
        
        try {
             String user = System.getenv("DB_USER");
             String databaseName = System.getenv("DB_NAME"); 
             String password = System.getenv("DB_PASSWORD");
             String url = System.getenv("URL");
             conn = DriverManager.getConnection(url + databaseName, user, password);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }

        return conn;
    }

    public void createTable(Connection connection) {
        try {
            String query = """
                CREATE TABLE IF NOT EXISTS transactions (
                    transaction_id SERIAL PRIMARY KEY,
                    amount NUMERIC(10,2) NOT NULL CHECK (amount > 0),
                    type VARCHAR(10) NOT NULL
                        CHECK (type IN ('Expense', 'Income')),
                    category VARCHAR(25) NOT NULL,
                    description VARCHAR(90)
                );
            """;
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            System.out.println("Cannot create table: " + e.getMessage());
        }
    }
}
