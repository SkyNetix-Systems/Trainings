import java.sql.*;
import java.util.Scanner;

public class JdbcMutations {
    static long insertCourse(Connection connection, String title, double price) throws SQLException {
        String sql = "INSERT INTO courses (title, price) VALUES (?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, title);
            statement.setDouble(2, price);

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }

                throw new SQLException("Course inserted but no ID returned");
            }

        }
    }

    static int updateCourse(Connection connection, long courseId, double newPrice) throws SQLException {
        String sql = "UPDATE courses SET price = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, newPrice);
            statement.setLong(2, courseId);

            return statement.executeUpdate();
        }
    }

    static void main() {
        String DB_URL = "jdbc:postgresql://localhost:5432/chaidatabase";
        String DB_USERNAME = "username";
        String DB_PASSWORD = "password";

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            // Scanner scanner = new Scanner(System.in);

            // System.out.println("Enter title of course: ");
            // String title = scanner.nextLine();

            // System.out.println("Enter price of course: ");
            // double price = scanner.nextDouble();

            // insertCourse(connection, title, price);

            System.out.println(updateCourse(connection, 11, 99.99));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
