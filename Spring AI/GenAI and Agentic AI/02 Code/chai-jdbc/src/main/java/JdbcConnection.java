import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnection {
    static void main() {
        String DB_URL = "jdbc:postgresql://localhost:5432/chaidatabase";
        String DB_USERNAME = "username";
        String DB_PASSWORD = "password";

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            System.out.println("Connected: " + !connection.isClosed());
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductName());
            System.out.println("Driver: " + connection.getMetaData().getDriverName());

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
