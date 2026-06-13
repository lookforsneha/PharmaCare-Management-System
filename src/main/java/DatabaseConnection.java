import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection 
{
    private static final String URL = "jdbc:postgresql://localhost:5432/pharmacare";
    private static final String USER = "postgres";
    private static final String PASSWORD = "welcome";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static Connection initializeDatabase() throws SQLException, ClassNotFoundException {
        return getConnection(); // Reusing getConnection() to avoid duplicate code
    }
}