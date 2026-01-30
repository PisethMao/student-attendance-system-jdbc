package co.istad.jdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/student_attendance";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Piseth1711*#";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL Driver Not Found!!!" + e);
        }
    }

    public static Connection getConnection() throws SQLException {
        Properties props = new Properties();
        props.put("user", USER);
        props.put("password", PASSWORD);
        return DriverManager.getConnection(DB_URL, props);
    }
}
