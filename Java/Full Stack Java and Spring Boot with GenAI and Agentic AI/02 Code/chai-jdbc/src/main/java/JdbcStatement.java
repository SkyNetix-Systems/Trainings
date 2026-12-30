import java.sql.*;
import java.util.Scanner;

public class JdbcStatement {
    static void findCourseByTitle(Connection connection, String title) {
        String sql = "SELECT id, title FROM courses WHERE title = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    long id = result.getLong("id");
                    String courseTitle = result.getString("title");

                    System.out.println(id + " - " + courseTitle);
                }
            }
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
    }

    static void main() {
        String DB_URL = "jdbc:postgresql://localhost:5432/chaidatabase";
        String DB_USERNAME = "username";
        String DB_PASSWORD = "password";

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter a course title: ");

            String title = scanner.nextLine();

            findCourseByTitle(connection, title);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
